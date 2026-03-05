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
import spreadsheet.Model.Expression.Addition;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Sum;
import spreadsheet.Model.Expression.Terminal;

public class CellObserverTest {

  private CellRepository repository;
  private Cell A1, A2, A3, B1, B2, C1, C2, D1, D2;
  private Cell testCell;

  @BeforeEach
  public void setCells() {
    // Put numbers into different cells
    CellRepository.resetInstance();
    repository = CellRepository.getInstance();
    A1 = repository.getReferenceCell(0, 0);
    A2 = repository.getReferenceCell(1, 0);
    A3 = repository.getReferenceCell(2, 0);
    B1 = repository.getReferenceCell(0, 1);
    B2 = repository.getReferenceCell(1, 1);
    C1 = repository.getReferenceCell(0, 2);
    C2 = repository.getReferenceCell(1, 2);
    D1 = repository.getReferenceCell(0, 3);
    D2 = repository.getReferenceCell(1, 3);
    A1.setCellValue(new CellValue(123));
    A2.setCellValue(new CellValue(1));
    A3.setCellValue(new CellValue(1.5));
    B1.setCellValue(new CellValue(2));
    B2.setCellValue(new CellValue(3));
    C1.setCellValue(new CellValue(4));
    C2.setCellValue(new CellValue(5));
    D1.setCellValue(new CellValue(6));
    D2.setCellValue(new CellValue(7));

    testCell = new Cell(null);
  }

  @Test
  public void singleCellReference() {
    CellReference ref = new CellReference("A1");
    testCell.setExpression(ref);
    A1.addObserverCell(testCell);
    assertEquals(123, testCell.getCellValue().asDouble());

    // Update A1 value and notify observers
    A1.setCellValue(new CellValue(321));
    A1.notifyObservers();
    assertEquals(321, testCell.getCellValue().asDouble());
  }

  @Test
  public void singleCellReferenceInExpression() {
    CellReference ref = new CellReference("A1");
    Terminal num = new Terminal(new CellValue(5));
    Addition add = new Addition(ref, num); // A1 + 5
    testCell.setExpression(add);
    A1.addObserverCell(testCell);
    assertEquals(123 + 5, testCell.getCellValue().asDouble());

    // Update A1 value and notify observers
    A1.setCellValue(new CellValue(10));
    A1.notifyObservers();
    assertEquals(10 + 5, testCell.getCellValue().asDouble());

    // Update a different cell and verify that testCell is not updated
    B1.setCellValue(new CellValue(10));
    B1.notifyObservers();
    assertEquals(10 + 5, testCell.getCellValue().asDouble());
  }

  @Test
  public void twoCellReferencesInExpression() {
    CellReference ref1 = new CellReference("A2");
    CellReference ref2 = new CellReference("D2");
    Multiplication mul = new Multiplication(ref1, ref2); // A2 * D2
    testCell.setExpression(mul);
    A2.addObserverCell(testCell);
    D2.addObserverCell(testCell);
    assertEquals(1 * 7, testCell.getCellValue().asDouble());

    // Update A2 value and see if testCell is updated
    A2.setCellValue(new CellValue(10));
    A2.notifyObservers();
    assertEquals(10 * 7, testCell.getCellValue().asDouble());

    // Update D2 value and see if testCell is updated
    D2.setCellValue(new CellValue(2));
    D2.notifyObservers();
    assertEquals(10 * 2, testCell.getCellValue().asDouble());
  }

  @Test
  public void cellGroupInAggregate() {
    CellReference ref = new CellReference("A1:C2");
    Sum sum = new Sum(ref); // SUM(A1:C2)
    testCell.setExpression(sum);
    A1.addObserverCell(testCell);
    A2.addObserverCell(testCell);
    B1.addObserverCell(testCell);
    B2.addObserverCell(testCell);
    C1.addObserverCell(testCell);
    C2.addObserverCell(testCell);

    assertEquals(138, testCell.getCellValue().asDouble());

    // Update A2 value and see if testCell is updated
    A2.setCellValue(new CellValue(11));
    A2.notifyObservers();
    assertEquals(148, testCell.getCellValue().asDouble());

    // Update D2 value and verify that testCell is not updated
    D2.setCellValue(new CellValue(2));
    D2.notifyObservers();
    assertEquals(148, testCell.getCellValue().asDouble());
  }

  @Test
  public void removeAfterEvaluating() {
    CellReference ref = new CellReference("A1:A2");
    Sum sum = new Sum(ref); // SUM(A1:A2)
    testCell.setExpression(sum);
    A1.addObserverCell(testCell);
    A2.addObserverCell(testCell);

    // A1 + A2
    assertEquals(124, testCell.getCellValue().asDouble());

    // Remove A1 as a dependency, then update A1
    A1.removeObserverCell(testCell);
    A1.setCellValue(new CellValue(-5));
    A1.notifyObservers();
    // testCell does not update
    assertEquals(124, testCell.getCellValue().asDouble());
  }

  @Test
  public void updateCellExpressionInExpression() {
    CellReference ref = new CellReference("A2");
    Terminal num = new Terminal(new CellValue(5));
    Addition add = new Addition(ref, num); // A2 + 5
    testCell.setExpression(add);
    A2.addObserverCell(testCell);
    assertEquals(1 + 5, testCell.getCellValue().asDouble());

    // Update A1 expression and notify observers
    A2.setExpression(new Addition(
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2))));
    A2.notifyObservers();
    assertEquals(1 + 2 + 5, testCell.getCellValue().asDouble());
  }

}
