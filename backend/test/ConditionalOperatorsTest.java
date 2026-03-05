/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.IncompleteEqualTo;
import spreadsheet.Model.Expression.IncompleteGreaterThanOrEqualTo;
import spreadsheet.Model.Expression.IncompleteLessThan;
import spreadsheet.Model.Expression.IncompleteLessThanOrEqualTo;
import spreadsheet.Model.Expression.IncompleteOr;
import spreadsheet.Model.Expression.SumIf;
import spreadsheet.Model.Expression.CountIf;
import spreadsheet.Model.Expression.Terminal;

public class ConditionalOperatorsTest {
  private CellRepository repository;

  @BeforeEach
  public void setCells() {
    // Put numbers into different cells
    CellRepository.resetInstance();
    repository = CellRepository.getInstance();
    repository.addCellComponent(0, 0, new Cell(new CellValue(Double.valueOf(1)))); // A1=1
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
  public void sumIfEqualsOne() {
    // SUMIF(1 =, A1:B2, 1, 2) = SUM(A1, A2, 1)
    SumIf c = new SumIf(
        new IncompleteEqualTo(new Terminal(new CellValue(1))),
        new CellReference("A1:B2"),
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2)));
    CellValue evaluated = c.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(1 + 1 + 1, evaluated.asDouble());
  }

  @Test
  public void sumIfGreaterThanTwo() {
    // SUMIF(2 <, A1:C2, 0, 5) = SUM(B2, C1, C2, 5)
    SumIf c = new SumIf(
        new IncompleteLessThan(new Terminal(new CellValue(2))),
        new CellReference("A1:C2"),
        new Terminal(new CellValue(0)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = c.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(3 + 4 + 5 + 5, evaluated.asDouble());
  }

  @Test
  public void sumIfLessThenOrEqualToC1() {
    // SUMIF(C1 >=, A1:D3, 1, 5) = SUM(A1, A2, A3, B1, B2, 1)
    SumIf c = new SumIf(
        new IncompleteGreaterThanOrEqualTo(new CellReference("C1")),
        new CellReference("A1:D3"),
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = c.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(1 + 1 + 1.5 + 2 + 3 + 4 + 1, evaluated.asDouble());
  }

  @Test
  public void sumIfGreaterThanZero() {
    // SUMIF(0 <=, B1:B3) = SUM(B1, B2)
    SumIf c = new SumIf(
        new IncompleteLessThanOrEqualTo(new Terminal(new CellValue(0))),
        new CellReference("B1:B3"));
    CellValue evaluated = c.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(2 + 3, evaluated.asDouble());
  }

  @Test
  public void countIfEqualsOne() {
    // COUNTIF(1 =, A1:B2, 1, 2) = COUNT(A1, A2, 1)
    CountIf c = new CountIf(
        new IncompleteEqualTo(new Terminal(new CellValue(1))),
        new CellReference("A1:B2"),
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2)));
    CellValue evaluated = c.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(3, evaluated.asDouble());
  }

  @Test
  public void countIfGreaterThanTwo() {
    // COUNTIF(2 <, A1:C2, 0, 5) = COUNT(B2, C1, C2, 5)
    CountIf c = new CountIf(
        new IncompleteLessThan(new Terminal(new CellValue(2))),
        new CellReference("A1:C2"),
        new Terminal(new CellValue(0)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = c.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(4, evaluated.asDouble());
  }

  @Test
  public void countIfLessThenOrEqualToC1() {
    // COUNTIF(C1 >=, A1:D3, 1, 5) = COUNT(A1, A2, A3, B1, B2, C1, 1)
    CountIf c = new CountIf(
        new IncompleteGreaterThanOrEqualTo(new CellReference("C1")),
        new CellReference("A1:D3"),
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = c.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(7, evaluated.asDouble());
  }

  @Test
  public void countIfFalseOr() {
    // COUNTIF(FALSE ||, TRUE, FALSE, 0, 1) = COUNT(TRUE, 1)
    CountIf c = new CountIf(
        new IncompleteOr(new Terminal(new CellValue(false))),
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false)),
        new Terminal(new CellValue(0)),
        new Terminal(new CellValue(1)));
    CellValue evaluated = c.evaluate();
    assertTrue(evaluated.isInteger());
    assertEquals(2, evaluated.asDouble());
  }

  @Test
  public void sumIfToString() {
    // SUMIF(0 <=, B1:B3)
    SumIf c = new SumIf(
        new IncompleteLessThanOrEqualTo(new Terminal(new CellValue(0))),
        new CellReference("B1:B3"));
    assertEquals("SUMIF(0 <=, B1:B3)", c.toString());
  }

  @Test
  public void countIfToString() {
    // COUNTIF(0 <=, B1:B3)
    CountIf c = new CountIf(
        new IncompleteLessThanOrEqualTo(new Terminal(new CellValue(0))),
        new CellReference("B1:B3"));
    assertEquals("COUNTIF(0 <=, B1:B3)", c.toString());
  }

}
