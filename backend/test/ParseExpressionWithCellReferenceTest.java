/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.ExpressionParser;

import org.junit.jupiter.api.BeforeEach;

public class ParseExpressionWithCellReferenceTest {
  private CellRepository repository;

  @BeforeEach
  public void setCells() {
    // Put numbers into different cells
    CellRepository.resetInstance();
    repository = CellRepository.getInstance();
    repository.addCellComponent(0, 0, new Cell(new CellValue(Double.valueOf(123)))); // A1=123
    repository.addCellComponent(1, 0, new Cell(new CellValue(Double.valueOf(1)))); // A2=1
    repository.addCellComponent(2, 0, new Cell(new CellValue(Double.valueOf(1.5)))); // A3=1.5
    repository.addCellComponent(0, 1, new Cell(new CellValue(Double.valueOf(2)))); // B1=2
    repository.addCellComponent(1, 1, new Cell(new CellValue(Double.valueOf(3)))); // B2=3
    repository.addCellComponent(0, 2, new Cell(new CellValue(Double.valueOf(4)))); // C1=4
    repository.addCellComponent(1, 2, new Cell(new CellValue(Double.valueOf(5)))); // C2=5
    repository.addCellComponent(0, 3, new Cell(new CellValue(Double.valueOf(6)))); // D1=6
    repository.addCellComponent(1, 3, new Cell(new CellValue(Double.valueOf(7)))); // D2=7
  }

  @Test
  public void singularCellReference() {
    String raw = "=A3";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(1.5, value.asDouble());
  }

  @Test
  public void additionOfSingleCellReferences() {
    String raw = "=A3+B1";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(3.5, value.asDouble());
  }

  @Test
  public void cellRangeColReference() {
    String raw = "=A1:A3";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue evaluated = expression.evaluate();
    assertFalse(evaluated.isEmpty());
    assertFalse(evaluated.isDouble());
    assertTrue(evaluated.isList());

    List<?> values = evaluated.asList();
    assertEquals(3, values.size());

    // Make sure each list element is a double
    assertTrue(values.stream().map(e -> (CellValue) e).allMatch(CellValue::isDouble));
  }

  @Test
  public void additionWithCellRangeCausesError() {
    // For arithmetic operations, operands must be convertible to Double
    String raw = "=A1:A3 + 1";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertThrows(RuntimeException.class, () -> expression.evaluate());
  }

  @Test
  public void sumWithSingleCellReference() {
    String raw = "=SUM(A1)";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue evaluated = expression.evaluate();
    assertEquals(123, evaluated.asDouble());
  }

  @Test
  public void sumWithCellRange() {
    String raw = "=SUM(A1:A3)";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue evaluated = expression.evaluate();
    assertEquals(125.5, evaluated.asDouble());
  }
}
