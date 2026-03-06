/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.*;
import spreadsheet.Model.Parser.ExpressionParser;

/**
 * Test parsing an expression then evaluating it
 */
public class ParseAndEvaluateTest {

  @Test
  public void parserTest1() {
    String raw = "=4 * (5/2 + (3 - 1) * (-4 + 1/2))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-18.0, value.asDouble());
  }

  @Test
  public void parserTest2() {
    String raw = "=4 * (5/2 + (3 - 1) * (-4 + 1/2))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-18.0, value.asDouble());
  }

  @Test
  public void parserTest3() {
    String raw = "-5 * 2 + (1 - 6 / (3 - 8 / (3 + 5)))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-12, value.asDouble());
  }

  @Test
  public void parserTest4() {
    String raw = "=2 + 3 * 4";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(14.0, value.asDouble());
  }

  @Test
  public void parserTest5() {
    String raw = "=((2 + 3) * (4 + 5))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(45.0, value.asDouble());
  }

  @Test
  public void parserTest6() {
    String raw = "=7 - 2 * 3 + 4 / 2";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(3.0, value.asDouble());
  }

  @Test
  public void parserTest7() {
    String raw = "=-1 * (3 + 2) * (4 - 6)";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(10.0, value.asDouble());
  }

  @Test
  public void parserTest8() {
    String raw = "=5 + ((1 + 2) * 4) - 3";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(14.0, value.asDouble());
  }

  @Test
  public void parserTest9() {
    String raw = "=8 / 2 / 2";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(2.0, value.asDouble());
  }

  @Test
  public void parserTest10() {
    String raw = "=3 + -2 * (6 / 3 - 1)";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(1.0, value.asDouble());
  }

  @Test
  public void parserTest11() {
    String raw = "=MAX(1, 5, 2, 8, -4)";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(8, value.asDouble());
  }

  @Test
  public void parserTest12() {
    String raw = "=MIN(1, 5, 2, 8, -4)";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-4, value.asDouble());
  }

  @Test
  public void parserTest13() {
    String raw = "=MEDIAN(1, 5, 2, 8, -4)";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(2, value.asDouble());
  }

  @Test
  public void parserTest14() {
    String raw = "=MEDIAN(1, 5, 2, 8, -4, 4)";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(3, value.asDouble());
  }

}
