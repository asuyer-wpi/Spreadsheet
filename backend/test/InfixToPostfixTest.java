/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import spreadsheet.Model.Parser.DefaultExpressionFactory;
import spreadsheet.Model.Parser.DefaultTokenProperties;
import spreadsheet.Model.Parser.ParserException;
import spreadsheet.Model.Parser.ShuntingYardParser;
import spreadsheet.Model.Parser.Token;
import spreadsheet.Model.Parser.TokenStream;
import spreadsheet.Model.Parser.Tokens.CellReferenceToken;
import spreadsheet.Model.Parser.Tokens.CloseParenthesisToken;
import spreadsheet.Model.Parser.Tokens.IdentifierToken;
import spreadsheet.Model.Parser.Tokens.NumberToken;
import spreadsheet.Model.Parser.Tokens.OpenParenthesisToken;
import spreadsheet.Model.Parser.Tokens.OperatorToken;
import spreadsheet.Model.Parser.Tokens.SeparatorToken;

@TestInstance(Lifecycle.PER_CLASS)
public class InfixToPostfixTest {

  private Method infixToPostfix;
  private ShuntingYardParser parser;
  private TokenStream stream;

  @BeforeAll
  public void init() throws NoSuchMethodException, SecurityException {
    // Construct the `postfixToExpression` method of the `ExpressionParser` class
    // so that it can be tested in isolation
    Class<?> clazz = ShuntingYardParser.class;
    infixToPostfix = clazz.getDeclaredMethod("infixToPostfix", TokenStream.class);
    infixToPostfix.setAccessible(true);
  }

  @BeforeEach
  public void setup() {
    stream = new TokenStream();
    parser = new ShuntingYardParser(
      new DefaultTokenProperties(),
      new DefaultExpressionFactory()
    );
  }

  /**
   * Invokes the {@code infixToPostfix} method and sets {@code stream} to the
   * return value.
   */
  public void invoke() {
    stream = (TokenStream) assertDoesNotThrow(() -> infixToPostfix.invoke(parser, stream));
  }

  @Test
  public void oneNumber() {
    stream.append(new NumberToken("123"));
    invoke();
    assertEquals("123", stream.pop().getLexeme());
  }

  @Test
  public void simpleArithmeticExpression1() {
    // 123 + 321 -> 123 312 +
    stream.append(new NumberToken("123"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("321"));
    invoke();
    assertEquals("123", stream.pop().getLexeme());
    assertEquals("321", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
  }

  @Test
  public void simpleArithmeticExpression2() {
    // 3.5 / 5 -> 3.5 5 /
    stream.append(new NumberToken("3.5"));
    stream.append(new OperatorToken("/"));
    stream.append(new NumberToken("5"));
    invoke();
    assertEquals("3.5", stream.pop().getLexeme());
    assertEquals("5", stream.pop().getLexeme());
    assertEquals("/", stream.pop().getLexeme());
  }

  @Test
  public void twoOperatorSamePrecedence() {
    // 1 + 2 - 3 -> 1 2 + 3 -
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("-"));
    stream.append(new NumberToken("3"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("-", stream.pop().getLexeme());
  }

  @Test
  public void twoOperatorDifferentPrecedenceHigherFirst() {
    // Higher precedence first:
    // 1 * 2 - 3 -> 1 2 * 3 -
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("-"));
    stream.append(new NumberToken("3"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("-", stream.pop().getLexeme());
  }

  @Test
  public void twoOperatorDifferentPrecedenceLowerFirst() {
    // Lower precedence first:
    // 1 - 2 * 3 -> 1 2 3 * -
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("-"));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("3"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
    assertEquals("-", stream.pop().getLexeme());
  }

  @Test
  public void threeOperatorsDifferentPrecedenceHighestFirst() {
    // Highest precedence first:
    // 1 * 2 + 3 - 4 -> 1 2 * 3 + 4 -
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("3"));
    stream.append(new OperatorToken("-"));
    stream.append(new NumberToken("4"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
    assertEquals("4", stream.pop().getLexeme());
    assertEquals("-", stream.pop().getLexeme());
  }

  @Test
  public void threeOperatorsDifferentPrecedenceHighestMiddle() {
    // Highest precedence middle:
    // 1 + 2 * 3 - 4 -> 1 2 3 * + 4 -
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("3"));
    stream.append(new OperatorToken("-"));
    stream.append(new NumberToken("4"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
    assertEquals("4", stream.pop().getLexeme());
    assertEquals("-", stream.pop().getLexeme());
  }

  @Test
  public void threeOperatorsDifferentPrecedenceHighestLast() {
    // Highest precedence last:
    // 1 + 2 - 3 * 4 -> 1 2 + 3 4 * -
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("-"));
    stream.append(new NumberToken("3"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("4"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("4", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
    assertEquals("-", stream.pop().getLexeme());
  }

  @Test
  public void twoOperatorsWithParenthesis() {
    // (1 + 2) * 3 -> 1 2 + 3 *
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("2"));
    stream.append(new CloseParenthesisToken(")"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("3"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
  }

  @Test
  public void twoOperatorsWithParenthesisNotNeeded() {
    // (1 * 2) + 3 -> 1 2 * 3 +
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("2"));
    stream.append(new CloseParenthesisToken(")"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("3"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
  }

  @Test
  public void threeOperatorsNestedParenthesis1() {
    // (1 + (2 - 3)) * 4 -> 1 2 3 - + 4 *
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("-"));
    stream.append(new NumberToken("3"));
    stream.append(new CloseParenthesisToken(")"));
    stream.append(new CloseParenthesisToken(")"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("4"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("-", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
    assertEquals("4", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
  }

  @Test
  public void threeOperatorsNestedParenthesis2() {
    // 1 / ((2 + 3) * 4) -> 1 2 3 + 4 * /
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("/"));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("3"));
    stream.append(new CloseParenthesisToken(")"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("4"));
    stream.append(new CloseParenthesisToken(")"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
    assertEquals("4", stream.pop().getLexeme());
    assertEquals("*", stream.pop().getLexeme());
    assertEquals("/", stream.pop().getLexeme());
  }

  @Test
  public void simpleCallable() {
    // SUM(1, B2, 3) -> 1 2 3 SUM
    stream.append(new IdentifierToken("SUM"));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("1"));
    stream.append(new SeparatorToken(","));
    stream.append(new CellReferenceToken("B2"));
    stream.append(new SeparatorToken(","));
    stream.append(new NumberToken("3"));
    stream.append(new CloseParenthesisToken(")"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("B2", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("SUM", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme()); // <-- argument count token
  }

  @Test
  public void callableWithOperationInside() {
    // SUM(1, 2 + 3) -> 1 2 3 + SUM
    stream.append(new IdentifierToken("SUM"));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("1"));
    stream.append(new SeparatorToken(","));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("3"));
    stream.append(new CloseParenthesisToken(")"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("3", stream.pop().getLexeme());
    assertEquals("+", stream.pop().getLexeme());
    assertEquals("SUM", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme()); // <-- argument count token
  }

  @Test
  public void callableInsideOperation() {
    // 1 - SUM(2, A3) -> 1 2 A3 SUM -
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("-"));
    stream.append(new IdentifierToken("SUM"));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("2"));
    stream.append(new SeparatorToken(","));
    stream.append(new CellReferenceToken("A3"));
    stream.append(new CloseParenthesisToken(")"));
    invoke();
    assertEquals("1", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme());
    assertEquals("A3", stream.pop().getLexeme());
    assertEquals("SUM", stream.pop().getLexeme());
    assertEquals("2", stream.pop().getLexeme()); // <-- argument count token
    assertEquals("-", stream.pop().getLexeme());
  }

  // Test error cases

  @Test
  public void mismatchedParenthesis1() {
    // (1 + 2
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new NumberToken("2"));
    assertThrows(InvocationTargetException.class, () -> infixToPostfix.invoke(parser, stream));
  }

  @Test
  public void mismatchedParenthesis2() {
    // 1 + (2
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("2"));
    assertThrows(InvocationTargetException.class, () -> infixToPostfix.invoke(parser, stream));
  }

  @Test
  public void mismatchedParenthesis3() {
    // (1 + (2)
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("2"));
    stream.append(new CloseParenthesisToken(")"));
    assertThrows(InvocationTargetException.class, () -> infixToPostfix.invoke(parser, stream));
  }

  @Test
  public void validButWierdParenthesis() {
    // (1 + (2))
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("1"));
    stream.append(new OperatorToken("+"));
    stream.append(new OpenParenthesisToken("("));
    stream.append(new NumberToken("2"));
    stream.append(new CloseParenthesisToken(")"));
    stream.append(new CloseParenthesisToken(")"));
    invoke();
  }
}
