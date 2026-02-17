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
import spreadsheet.Model.Expression.Ave;
import spreadsheet.Model.Expression.Terminal;

import org.junit.jupiter.api.BeforeEach;

public class AveTest {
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
  public void aveOfOneConstant() {
    // AVE(5)
    Terminal n1 = new Terminal(new CellValue(5));
    Ave s = new Ave(n1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5, evaluated.asDouble());
  }

  @Test
  public void aveOfManyConstants() {
    // AVE(5, 10, -5)
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    Ave s = new Ave(n1, n2, n3);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(10 / 3.0, evaluated.asDouble());
  }

  @Test
  public void aveWithInnerArithmeticOperation() {
    // AVE(5 * 5, -5)
    Terminal n1 = new Terminal(new CellValue(5));
    Terminal n2 = new Terminal(new CellValue(5));
    Terminal n3 = new Terminal(new CellValue(-5));
    Multiplication a = new Multiplication(n1, n2);
    Ave s = new Ave(a, n3);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(10, evaluated.asDouble());
  }

  @Test
  public void aveWithInnerAve() {
    // AVE(10, AVE(1, 3)) = AVE(10, 2)
    Terminal n1 = new Terminal(new CellValue(10));
    Terminal n2 = new Terminal(new CellValue(1));
    Terminal n3 = new Terminal(new CellValue(3));
    Ave s1 = new Ave(n2, n3);
    Ave s2 = new Ave(n1, s1);
    CellValue evaluated = s2.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(6, evaluated.asDouble());
  }

  @Test
  public void aveInsideArithmeticExpression() {
    // -5 * AVE(4, 10)
    Terminal n1 = new Terminal(new CellValue(4));
    Terminal n2 = new Terminal(new CellValue(10));
    Terminal n3 = new Terminal(new CellValue(-5));
    Ave s = new Ave(n1, n2);
    Multiplication m = new Multiplication(n3, s);
    CellValue evaluated = m.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-35, evaluated.asDouble());
  }

  @Test
  public void aveWithCellReference() {
    // AVE(5, A1)
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference c1 = new CellReference("A1");
    Ave s = new Ave(n1, c1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(128 / 2.0, evaluated.asDouble());
  }

  @Test
  public void aveWithCellGroup() {
    // AVE(5, A1:A3)
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference cg1 = new CellReference("A1:A3");
    Ave s = new Ave(n1, cg1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals((5 + 123 + 1 + 1.5) / 4.0, evaluated.asDouble());
  }

  @Test
  public void aveWithEmptyCellReferences() {
    // AVE(5, D12); Should ignore empty cell "D12"
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference c1 = new CellReference("D12");
    Ave s = new Ave(n1, c1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5, evaluated.asDouble());
  }

  @Test
  public void aveOverCellGroupWithEmptyCell() {
    // AVE(5, A1:A10); should ignore empty cells in range A4:A10
    Terminal n1 = new Terminal(new CellValue(5));
    CellReference cg1 = new CellReference("A1:A10");
    Ave s = new Ave(n1, cg1);
    CellValue evaluated = s.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals((5 + 123 + 1 + 1.5) / 4.0, evaluated.asDouble());
  }

  @Test
  public void aveOfEmptyCell() {
    // AVE(D12); should cause error
    CellReference c1 = new CellReference("D12");
    Ave s = new Ave(c1);
    assertThrows(RuntimeException.class, () -> s.evaluate());
  }

  @Test
  public void aveOverEntirelyEmptyRange() {
    // AVE(E1:F6); all cells are emtpy, should cause error
    CellReference cg1 = new CellReference("E1:F3");
    Ave s = new Ave(cg1);
    assertThrows(RuntimeException.class, () -> s.evaluate());
  }

}
