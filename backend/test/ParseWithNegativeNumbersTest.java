/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.ExpressionParser2;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Tests parsing expressions that might confuse a minus operation with a
 * negative number.
 */
@TestInstance(Lifecycle.PER_CLASS)
public class ParseWithNegativeNumbersTest {

  private ExpressionParser2 parser;

  @BeforeAll
  public void init() {
    parser = new ExpressionParser2();
  }

  private Expression parse(String raw) {
    return assertDoesNotThrow(() -> parser.convertExpression(raw));
  }

  @Test
  public void minusAfterParenthesis() {
    Expression parsed = parse("(5 * 2) - 3");
    CellValue evaluated = parsed.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(7, evaluated.asDouble());
  }

  @Test
  public void minusAfterFunction() {
    Expression parsed = parse("SUM(5, 1, 8) - 3");
    CellValue evaluated = parsed.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(11, evaluated.asDouble());
  }

  @Test
  public void minusAfterDoubleClosedParenthesis() {
    Expression parsed = parse("(10 / (2 + 3)) - 7");
    CellValue evaluated = parsed.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-5, evaluated.asDouble());
  }

  @Test
  public void negativeNumberInArithmeticExpression() {
    // 2 * -5, not 2 * - 5
    Expression parsed = parse("2 * -5");
    CellValue evaluated = parsed.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-10, evaluated.asDouble());
  }

  @Test
  public void negativeNumberInFunction() {
    Expression parsed = parse("SUM(-5, -3)");
    CellValue evaluated = parsed.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-8, evaluated.asDouble());
  }

  @Test
  public void negativeDecrememted() {
    // --(-4)
    Expression parsed = parse("---4");
    CellValue evaluated = parsed.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-5, evaluated.asDouble());
  }

  @Test
  public void minusNegativeNumber() {
    // 2 - -3, not 2 (--3)
    Expression parsed = parse("2 - -3");
    CellValue evaluated = parsed.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5, evaluated.asDouble());
  }

}
