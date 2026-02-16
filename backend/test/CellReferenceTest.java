/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.CellReference;

public class CellReferenceTest {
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
  public void emptyCellReference() {
    CellReference ref = new CellReference("D12");
    CellValue evaluated = ref.evaluate();
    assertTrue(evaluated.isEmpty());
  }

  @Test
  public void singleCellReference() {
    CellReference ref = new CellReference("A1");
    CellValue evaluated = ref.evaluate();
    assertFalse(evaluated.isEmpty());
    assertTrue(evaluated.isDouble());
    assertEquals(123, evaluated.asDouble());
  }

  @Test
  public void singleRowReference() {
    CellReference ref = new CellReference("A1:D1");
    CellValue evaluated = ref.evaluate();
    assertFalse(evaluated.isEmpty());
    assertFalse(evaluated.isDouble());
    assertTrue(evaluated.isList());

    List<?> values = evaluated.asList();
    assertEquals(4, values.size());

    // Make sure each list element is a double
    assertTrue(values.stream().map(e -> (CellValue) e).allMatch(CellValue::isDouble));

    // List order should be: A1, B1, C1, D1
    assertEquals(123, ((CellValue) values.get(0)).asDouble());
    assertEquals(2, ((CellValue) values.get(1)).asDouble());
    assertEquals(4, ((CellValue) values.get(2)).asDouble());
    assertEquals(6, ((CellValue) values.get(3)).asDouble());
  }

  @Test
  public void singleColumnReference() {
    CellReference ref = new CellReference("A1:A3");
    CellValue evaluated = ref.evaluate();
    assertFalse(evaluated.isEmpty());
    assertFalse(evaluated.isDouble());
    assertTrue(evaluated.isList());

    List<?> values = evaluated.asList();
    assertEquals(3, values.size());

    // Make sure each list element is a double
    assertTrue(values.stream().map(e -> (CellValue) e).allMatch(CellValue::isDouble));

    // List order should be: A1, A2, A3
    assertEquals(123, ((CellValue) values.get(0)).asDouble());
    assertEquals(1, ((CellValue) values.get(1)).asDouble());
    assertEquals(1.5, ((CellValue) values.get(2)).asDouble());
  }

  @Test
  public void squareReference() {
    CellReference ref = new CellReference("A1:B2");
    CellValue evaluated = ref.evaluate();
    assertFalse(evaluated.isEmpty());
    assertFalse(evaluated.isDouble());
    assertTrue(evaluated.isList());

    List<?> values = evaluated.asList();
    assertEquals(4, values.size());

    // Make sure each list element is a double
    assertTrue(values.stream().map(e -> (CellValue) e).allMatch(CellValue::isDouble));

    // List order should be: A1, A2, B1, B2
    assertEquals(123, ((CellValue) values.get(0)).asDouble());
    assertEquals(1, ((CellValue) values.get(1)).asDouble());
    assertEquals(2, ((CellValue) values.get(2)).asDouble());
    assertEquals(3, ((CellValue) values.get(3)).asDouble());
  }

  @Test
  public void squareReferenceWithEmptyCells() {
    CellReference ref = new CellReference("A1:A10");
    CellValue evaluated = ref.evaluate();
    assertFalse(evaluated.isEmpty());
    assertFalse(evaluated.isDouble());
    assertTrue(evaluated.isList());

    // Should count all cells, including empty ones
    List<?> values = evaluated.asList();
    assertEquals(10, values.size());

    // First 3 elements should be Doubles, and all others should be empty
    List<CellValue> cellValues = values.stream().map(e -> (CellValue) e).toList();
    assertTrue(cellValues.stream().limit(3).allMatch(CellValue::isDouble));
    assertTrue(cellValues.stream().skip(3).allMatch(CellValue::isEmpty));
  }

  @Test
  public void toStringTest1() {
    CellReference ref = new CellReference("D7");
    assertEquals("D7", ref.toString());
  }

  @Test
  public void toStringTest2() {
    CellReference ref = new CellReference("D7:E9");
    assertEquals("D7:E9", ref.toString());
  }

  @Test
  public void invalidCellReferences() {
    assertThrows(IllegalArgumentException.class, () -> new CellReference("E7:A9"));
    assertThrows(IllegalArgumentException.class, () -> new CellReference("E7:E6"));
    assertDoesNotThrow(() -> new CellReference("E7:E7"));
  }

}
