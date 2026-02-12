/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Sum;
import spreadsheet.Model.Expression.Terminal;

import org.junit.jupiter.api.BeforeEach;

public class SumTest {
  private CellRepository repository;

  @BeforeEach
  public void setCells() {
    // Put numbers into different cells
    CellRepository.resetInstance();
    repository = CellRepository.getInstance();
    repository.addCellComponent(1, 1, new Cell(new CellValue(Double.valueOf(123)))); // A1=123
    repository.addCellComponent(2, 1, new Cell(new CellValue(Double.valueOf(1)))); // A2=1
    repository.addCellComponent(3, 1, new Cell(new CellValue(Double.valueOf(1.5)))); // A3=1.5
    repository.addCellComponent(1, 2, new Cell(new CellValue(Double.valueOf(2)))); // B1=2
    repository.addCellComponent(2, 2, new Cell(new CellValue(Double.valueOf(3)))); // B2=3
    repository.addCellComponent(1, 3, new Cell(new CellValue(Double.valueOf(4)))); // C1=4
    repository.addCellComponent(2, 3, new Cell(new CellValue(Double.valueOf(5)))); // C2=5
    repository.addCellComponent(1, 4, new Cell(new CellValue(Double.valueOf(6)))); // D1=6
    repository.addCellComponent(2, 5, new Cell(new CellValue(Double.valueOf(7)))); // D2=7
  }

  @Test
  public void sumOfOneConstant() {
    // SUM(5)
    Terminal n1 = new Terminal(new CellValue(5));
    Sum s = new Sum(n1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5, evaluated.asDouble());
  }

  @Test
  public void sumOfManyConstants() {
    // SUM(5, 10, -5)
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    Sum s = new Sum(n1, n2, n3);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(10, evaluated.asDouble());
  }

  @Test
  public void sumWithInnerArithmeticOperation() {
    // SUM(5 * 10, -5)
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    Multiplication a = new Multiplication(n1, n2);
    Sum s = new Sum(a, n3);
    ;
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(45, evaluated.asDouble());
  }

  @Test
  public void sumWithInnerSum() {
    // SUM(5, SUM(10, -5))
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    Sum s1 = new Sum(n2, n3);
    Sum s2 = new Sum(n1, s1);
    CellValue evaluated = s2.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(10, evaluated.asDouble());
  }

  @Test
  public void sumInsideArithmeticExpression() {
    // -5 * SUM(5, 10)
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    Sum s = new Sum(n1, n2);
    Multiplication m = new Multiplication(n3, s);
    CellValue evaluated = m.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-75, evaluated.asDouble());
  }

  @Test
  public void sumWithCellReference() {
    // SUM(5, A1)
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference c1 = new CellReference("A1");
    Sum s = new Sum(n1, c1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(128, evaluated.asDouble());
  }

  @Test
  public void sumWithCellGroup() {
    // SUM(5, A1:A3)
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference cg1 = new CellReference("A1:A3");
    Sum s = new Sum(n1, cg1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5 + 123 + 1 + 1.5, evaluated.asDouble());
  }

  @Test
  public void sumWithEmptyCellReferences() {
    // SUM(5, D12); Should ignore empty cell "D12"
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference c1 = new CellReference("D12");
    Sum s = new Sum(n1, c1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5, evaluated.asDouble());
  }

  @Test
  public void sumOverCellGroupWithEmptyCell() {
    // SUM(5, A1:A10); should ignore empty cells in range A4:A10
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference cg1 = new CellReference("A1:A10");
    Sum s = new Sum(n1, cg1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5 + 123 + 1 + 1.5, evaluated.asDouble());
  }

}
