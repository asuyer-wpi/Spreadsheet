/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.Class;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Sum;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Operation;
import spreadsheet.Model.Expression.Subtraction;
import spreadsheet.Model.Expression.Terminal;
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
public class PostfixToExpressionTest {

  private Method postfixToExpression;
  private Constructor<?> argCountToken;
  private ShuntingYardParser parser;
  private TokenStream stream;
  private Expression expression;

  @BeforeAll
  public void init() throws NoSuchMethodException, SecurityException, ClassNotFoundException {
    // Construct the `postfixToExpression` method of the `ExpressionParser` class
    // so that it can be tested in isolation
    Class<?> clazz = ShuntingYardParser.class;
    postfixToExpression = clazz.getDeclaredMethod("postfixToExpression", TokenStream.class);
    postfixToExpression.setAccessible(true);

    Class<?> ArgCountToken = Class.forName(clazz.getName() + "$ArgCountToken");
    argCountToken = ArgCountToken.getConstructor(ShuntingYardParser.class, Integer.class);
    argCountToken.setAccessible(true);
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
    expression = (Expression) assertDoesNotThrow(() -> postfixToExpression.invoke(parser, stream));
  }

  @Test
  public void oneNumber() {
    stream.append(new NumberToken("123"));
    invoke();
    assertInstanceOf(Terminal.class, expression);
  }

  @Test
  public void simpleArithmeticExpression() {
    // 123 312 + -> 123 + 321
    stream.append(new NumberToken("123"));
    stream.append(new NumberToken("321"));
    stream.append(new OperatorToken("+"));
    invoke();
    assertInstanceOf(Operation.class, expression);
    assertInstanceOf(Terminal.class, expression.getOperands().get(0));
    assertInstanceOf(Terminal.class, expression.getOperands().get(1));
    assertEquals(123, expression.getOperands().get(0).evaluate().asDouble());
    assertEquals(321, expression.getOperands().get(1).evaluate().asDouble());
  }

  @Test
  public void multipleOperatorExpression() {
    // 1 2 * 3 - -> 1 * 2 - 3
    stream.append(new NumberToken("1"));
    stream.append(new NumberToken("2"));
    stream.append(new OperatorToken("*"));
    stream.append(new NumberToken("3"));
    stream.append(new OperatorToken("-"));
    invoke();
    assertInstanceOf(Subtraction.class, expression);
    Expression left = expression.getOperands().get(0);
    Expression right = expression.getOperands().get(1);
    assertInstanceOf(Multiplication.class, left);
    assertInstanceOf(Terminal.class, right);
    assertEquals(3, right.evaluate().asDouble());
    Expression leftLeft = left.getOperands().get(0);
    Expression leftRight = left.getOperands().get(1);
    assertInstanceOf(Terminal.class, leftLeft);
    assertInstanceOf(Terminal.class, leftRight);
    assertEquals(1, leftLeft.evaluate().asDouble());
    assertEquals(2, leftRight.evaluate().asDouble());
  }

  @Test
  public void simpleAggregate()
      throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
    // 1 2 3 SUM -> SUM(1,2,3)
    stream.append(new NumberToken("1"));
    stream.append(new NumberToken("2"));
    stream.append(new NumberToken("3"));
    stream.append(new IdentifierToken("SUM"));
    stream.append((Token) argCountToken.newInstance(parser, 3)); // <-- arg count token
    invoke();
    assertInstanceOf(Sum.class, expression);
    assertInstanceOf(Terminal.class, expression.getOperands().get(0));
    assertInstanceOf(Terminal.class, expression.getOperands().get(1));
    assertInstanceOf(Terminal.class, expression.getOperands().get(2));
    assertEquals(1, expression.getOperands().get(0).evaluate().asDouble());
    assertEquals(2, expression.getOperands().get(1).evaluate().asDouble());
    assertEquals(3, expression.getOperands().get(2).evaluate().asDouble());
  }

}
