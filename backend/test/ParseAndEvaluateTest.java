/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.*;
import spreadsheet.Model.Parser.ExpressionParser;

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
}
