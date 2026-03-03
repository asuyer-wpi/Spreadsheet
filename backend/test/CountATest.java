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
import spreadsheet.Model.Expression.CountA;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Terminal;

import org.junit.jupiter.api.BeforeEach;

public class CountATest {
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
  public void countOfOneConstant() {
    // COUNTA(5)
    Terminal n1 = new Terminal(new CellValue(5));
    CountA s = new CountA(n1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(1, evaluated.asDouble());
  }

  @Test
  public void countOfManyConstants() {
    // COUNTA(5, 10, -5)
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    CountA s = new CountA(n1, n2, n3);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(3, evaluated.asDouble());
  }

  @Test
  public void countWithInnerArithmeticOperation() {
    // COUNTA(5 * 10, -5)
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    Multiplication a = new Multiplication(n1, n2);
    CountA s = new CountA(a, n3);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(2, evaluated.asDouble());
  }

  @Test
  public void countInsideArithmeticExpression() {
    // -5 * COUNTA(5, 10)
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    CountA s = new CountA(n1, n2);
    Multiplication m = new Multiplication(n3, s);
    CellValue evaluated = m.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-10, evaluated.asDouble());
  }

  @Test
  public void countWithCellReference() {
    // COUNTA(5, A1)
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference c1 = new CellReference("A1");
    CountA s = new CountA(n1, c1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(2, evaluated.asDouble());
  }

  @Test
  public void sumWithCellGroup() {
    // COUNTA(5, A1:A3)
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference cg1 = new CellReference("A1:A3");
    CountA s = new CountA(n1, cg1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(4, evaluated.asDouble());
  }

  @Test
  public void sumWithEmptyCellReferences() {
    // COUNTA(5, D12); Should not count empty cell "D12"
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference c1 = new CellReference("D12");
    CountA s = new CountA(n1, c1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(1, evaluated.asDouble());
  }

  @Test
  public void sumOverCellGroupWithEmptyCell() {
    // COUNTA(5, A1:A10); should not count empty cells in range A4:A10
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference cg1 = new CellReference("A1:A10");
    CountA s = new CountA(n1, cg1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(4, evaluated.asDouble());
  }

}
