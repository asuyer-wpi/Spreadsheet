/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import java.util.List;

import spreadsheet.Model.Expression.Abs;
import spreadsheet.Model.Expression.Addition;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.Count;
import spreadsheet.Model.Expression.Decrement;
import spreadsheet.Model.Expression.Division;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Increment;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Neg;
import spreadsheet.Model.Expression.Operation;
import spreadsheet.Model.Expression.Subtraction;
import spreadsheet.Model.Expression.Sum;
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Parser.DefaultExpressionFactory;
import spreadsheet.Model.Parser.Parser;
import spreadsheet.Model.Parser.ParserException;
import spreadsheet.Model.Parser.RecursiveDescentParser;
import spreadsheet.Model.Parser.Token;
import spreadsheet.Model.Parser.Tokens.*;
import spreadsheet.Model.Parser.TokenStream;

@TestInstance(Lifecycle.PER_CLASS)
public class RecursiveDescentParserTest {

  private Parser parser;
  private TokenStream stream;

  private void appendToken(Token token) {
    stream.append(token);
  }

  private Expression parse() {
    return assertDoesNotThrow(() -> parser.parse(stream));
  }

  @BeforeAll
  public void init() {
    parser = new RecursiveDescentParser(new DefaultExpressionFactory());
  }

  @BeforeEach
  public void setup() {
    stream = new TokenStream();
  }

  @Test
  public void nothing() {
    // Should not throw
    Expression result = parse();
    assertNull(result);
  }

  @Test
  public void justNumber() {
    appendToken(new NumberToken("10"));
    Expression result = parse();
    assertInstanceOf(Terminal.class, result);
  }

  @Test
  public void additionOfTwoNumbers() {
    appendToken(new NumberToken("10"));
    appendToken(new OperatorToken("+"));
    appendToken(new NumberToken("15"));
    Expression result = parse();
    assertInstanceOf(Operation.class, result);
    assertInstanceOf(Addition.class, result);
    Expression left = result.getOperands().get(0);
    Expression right = result.getOperands().get(1);
    assertInstanceOf(Terminal.class, left);
    assertInstanceOf(Terminal.class, right);
    assertEquals(10, left.evaluate().asDouble());
    assertEquals(15, right.evaluate().asDouble());
  }

  @Test
  public void divisionWithCellReference() {
    appendToken(new NumberToken("10"));
    appendToken(new OperatorToken("/"));
    appendToken(new CellReferenceToken("D2"));
    Expression result = parse();
    assertInstanceOf(Operation.class, result);
    assertInstanceOf(Division.class, result);
    Expression left = result.getOperands().get(0);
    Expression right = result.getOperands().get(1);
    assertInstanceOf(Terminal.class, left);
    assertInstanceOf(CellReference.class, right);
    assertEquals(10, left.evaluate().asDouble());
  }

  @Test
  public void sumWithNumbersAndCellReferencecs() {
    appendToken(new IdentifierToken("SUM"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("10"));
    appendToken(new SeparatorToken(","));
    appendToken(new CellReferenceToken("D2"));
    appendToken(new SeparatorToken(","));
    appendToken(new CellReferenceToken("A2:C12"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Operation.class, result);
    assertInstanceOf(Sum.class, result);
    List<Expression> operands = result.getOperands();
    assertEquals(3, operands.size());
    assertInstanceOf(Terminal.class, operands.get(0));
    assertInstanceOf(CellReference.class, operands.get(1));
    assertInstanceOf(CellReference.class, operands.get(2));
  }

  @Test
  public void multipleAdditions() {
    // 10 + 20 + 30 = (10 + 20) + 30
    appendToken(new NumberToken("10"));
    appendToken(new OperatorToken("+"));
    appendToken(new NumberToken("20"));
    appendToken(new OperatorToken("+"));
    appendToken(new NumberToken("30"));
    Expression result = parse();
    assertInstanceOf(Addition.class, result);
    Expression left = result.getOperands().get(0);
    Expression right = result.getOperands().get(1);
    assertInstanceOf(Addition.class, left);
    assertInstanceOf(Terminal.class, right);
    assertEquals(30, right.evaluate().asDouble());
    Expression leftLeft = left.getOperands().get(0);
    Expression leftRight = left.getOperands().get(1);
    assertInstanceOf(Terminal.class, leftLeft);
    assertInstanceOf(Terminal.class, leftRight);
    assertEquals(10, leftLeft.evaluate().asDouble());
    assertEquals(20, leftRight.evaluate().asDouble());
  }

  @Test
  public void additionAndDivisionTogether1() {
    // 10 + 20 / 2 = 10 + (20 / 2)
    appendToken(new NumberToken("10"));
    appendToken(new OperatorToken("+"));
    appendToken(new NumberToken("20"));
    appendToken(new OperatorToken("/"));
    appendToken(new NumberToken("2"));
    Expression result = parse();
    assertInstanceOf(Addition.class, result);
    Expression left = result.getOperands().get(0);
    Expression right = result.getOperands().get(1);
    assertInstanceOf(Terminal.class, left);
    assertInstanceOf(Division.class, right);
    assertEquals(10, left.evaluate().asDouble());
    Expression rightLeft = right.getOperands().get(0);
    Expression rightRight = right.getOperands().get(1);
    assertInstanceOf(Terminal.class, rightLeft);
    assertInstanceOf(Terminal.class, rightRight);
    assertEquals(20, rightLeft.evaluate().asDouble());
    assertEquals(2, rightRight.evaluate().asDouble());
  }

  @Test
  public void additionAndDivisionTogether2() {
    // 10 / 20 - 2 = (10 / 20) - 2
    appendToken(new NumberToken("10"));
    appendToken(new OperatorToken("/"));
    appendToken(new NumberToken("20"));
    appendToken(new OperatorToken("-"));
    appendToken(new NumberToken("2"));
    Expression result = parse();
    assertInstanceOf(Subtraction.class, result);
    Expression left = result.getOperands().get(0);
    Expression right = result.getOperands().get(1);
    assertInstanceOf(Division.class, left);
    assertInstanceOf(Terminal.class, right);
    assertEquals(2, right.evaluate().asDouble());
    Expression leftLeft = left.getOperands().get(0);
    Expression leftRight = left.getOperands().get(1);
    assertInstanceOf(Terminal.class, leftLeft);
    assertInstanceOf(Terminal.class, leftRight);
    assertEquals(10, leftLeft.evaluate().asDouble());
    assertEquals(20, leftRight.evaluate().asDouble());
  }

  @Test
  public void incremementToken() {
    appendToken(new OperatorToken("++"));
    appendToken(new NumberToken("15"));
    Expression result = parse();
    assertInstanceOf(Increment.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(16, result.evaluate().asDouble());
  }

  @Test
  public void doubleIncrementToken() {
    appendToken(new OperatorToken("++"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new OperatorToken("++"));
    appendToken(new NumberToken("15"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Increment.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Increment.class, op);
    op = op.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(17, result.evaluate().asDouble());
  }

  @Test
  public void decrementToken() {
    appendToken(new OperatorToken("--"));
    appendToken(new NumberToken("15"));
    Expression result = parse();
    assertInstanceOf(Decrement.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(14, result.evaluate().asDouble());
  }

  @Test
  public void doubleDecrementToken() {
    appendToken(new OperatorToken("--"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new OperatorToken("--"));
    appendToken(new NumberToken("15"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Decrement.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Decrement.class, op);
    op = op.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(13, result.evaluate().asDouble());
  }

  @Test
  public void incrementDecrement() {
    appendToken(new OperatorToken("++"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new OperatorToken("--"));
    appendToken(new NumberToken("15"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Increment.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Decrement.class, op);
    op = op.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(15, result.evaluate().asDouble());
  }

  @Test
  public void incrementAnAggregate() {
    appendToken(new OperatorToken("++"));
    appendToken(new IdentifierToken("COUNT"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("15"));
    appendToken(new SeparatorToken(","));
    appendToken(new NumberToken("20"));
    appendToken(new SeparatorToken(","));
    appendToken(new NumberToken("25"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Increment.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Count.class, op);
    assertEquals(4, result.evaluate().asDouble());
  }

  @Test
  public void negToken() {
    appendToken(new IdentifierToken("NEG"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("15"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Neg.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(-15, result.evaluate().asDouble());
  }

  @Test
  public void negOfArithemtic() {
    // NEG(15 + 25)
    appendToken(new IdentifierToken("NEG"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("15"));
    appendToken(new OperatorToken("+"));
    appendToken(new NumberToken("25"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Neg.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Addition.class, op);
    assertInstanceOf(Terminal.class, op.getOperands().get(0));
    assertInstanceOf(Terminal.class, op.getOperands().get(1));
    assertEquals(-40, result.evaluate().asDouble());
  }

  @Test
  public void doubleNegToken() {
    // NEG(NEG(15))
    appendToken(new IdentifierToken("NEG"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new IdentifierToken("NEG"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("15"));
    appendToken(new CloseParenthesisToken(")"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Neg.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Neg.class, op);
    op = op.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(15, result.evaluate().asDouble());
  }

  @Test
  public void absOfPositive() {
    appendToken(new IdentifierToken("ABS"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("15"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Abs.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(15, result.evaluate().asDouble());
  }

  @Test
  public void absOfNegative() {
    appendToken(new IdentifierToken("ABS"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("-15"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Abs.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Terminal.class, op);
    assertEquals(15, result.evaluate().asDouble());
  }

  @Test
  public void absOfArithemtic() {
    // ABS(2 * -4)
    appendToken(new IdentifierToken("ABS"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("2"));
    appendToken(new OperatorToken("*"));
    appendToken(new NumberToken("-4"));
    appendToken(new CloseParenthesisToken(")"));
    Expression result = parse();
    assertInstanceOf(Abs.class, result);
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Multiplication.class, op);
    assertInstanceOf(Terminal.class, op.getOperands().get(0));
    assertInstanceOf(Terminal.class, op.getOperands().get(1));
    assertEquals(8, result.evaluate().asDouble());
  }

  // TODO: Once implemented try parsing boolean expressions

  // Error tests

  /**
   * Attempt to parse an invalid stream, asserting that it fails, then return
   * the error message.
   */
  private String parseWithError() {
    Throwable exception = assertThrows(ParserException.class, () -> parser.parse(stream));
    return exception.getMessage();
  }

  @Test
  public void mismatchedParenthesis1() {
    // (1 + 2
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("1"));
    appendToken(new OperatorToken("+"));
    appendToken(new NumberToken("2"));
    assertEquals("Expected ')' after expression", parseWithError());
  }

  @Test
  public void mismatchedParenthesis2() {
    // (1 + (2)
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("1"));
    appendToken(new OperatorToken("+"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("2"));
    appendToken(new CloseParenthesisToken(")"));
    assertEquals("Expected ')' after expression", parseWithError());
  }

  @Test
  public void mismatchedParenthesis3() {
    // 1 + (2))
    appendToken(new NumberToken("1"));
    appendToken(new OperatorToken("+"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("2"));
    appendToken(new CloseParenthesisToken(")"));
    appendToken(new CloseParenthesisToken(")"));
    assertEquals("Unexpected token: ')'", parseWithError());
  }

  @Test
  public void extraToken() {
    // 1 2
    appendToken(new NumberToken("1"));
    appendToken(new NumberToken("2"));
    assertEquals("Unexpected token: '2'", parseWithError());
  }

  @Test
  public void missingFirstOperand() {
    // + 2
    appendToken(new OperatorToken("+"));
    appendToken(new NumberToken("2"));
    assertEquals("Unexpected token: '+'", parseWithError());
  }

  @Test
  public void missingParenthesisAfterFunction() {
    // SUM 2
    appendToken(new IdentifierToken("SUM"));
    appendToken(new NumberToken("2"));
    assertEquals("Expected '(' after token: 'SUM'", parseWithError());
  }

  @Test
  public void ifWithTooFewArgs() {
    appendToken(new IdentifierToken("IF"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new BooleanToken("TRUE"));
    appendToken(new SeparatorToken(","));
    appendToken(new NumberToken("2"));
    appendToken(new CloseParenthesisToken(")"));
    assertEquals("Operator 'IF' got wrong number of arguments", parseWithError());
  }

  @Test
  public void ifWithTooManyArgs() {
    // IF(TRUE, 2, 4, 6)
    appendToken(new IdentifierToken("IF"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new BooleanToken("TRUE"));
    appendToken(new SeparatorToken(","));
    appendToken(new NumberToken("2"));
    appendToken(new SeparatorToken(","));
    appendToken(new NumberToken("4"));
    appendToken(new SeparatorToken(","));
    appendToken(new NumberToken("6"));
    appendToken(new CloseParenthesisToken(")"));
    assertEquals("Operator 'IF' got wrong number of arguments", parseWithError());
  }


  @Test
  public void negWithWrongNumberOfArgs() {
    appendToken(new IdentifierToken("NEG"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("4"));
    appendToken(new SeparatorToken(","));
    appendToken(new NumberToken("2"));
    appendToken(new CloseParenthesisToken(")"));
    assertEquals("Operator 'NEG' got wrong number of arguments", parseWithError());
  }

  @Test
  public void absWithWrongNumberOfArgs() {
    appendToken(new IdentifierToken("ABS"));
    appendToken(new OpenParenthesisToken("("));
    appendToken(new NumberToken("4"));
    appendToken(new SeparatorToken(","));
    appendToken(new NumberToken("2"));
    appendToken(new CloseParenthesisToken(")"));
    assertEquals("Operator 'ABS' got wrong number of arguments", parseWithError());
  }

}
