/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Controller;

import java.util.ArrayList;
import java.util.List;

import spreadsheet.Model.CellCoord;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Cell.CellValue;

/**
 * Command used to update the value or expression of a {@code Cell}.
 */
public class CellUpdateRequest implements SpreadsheetRequest {

  private CellCoord coord;
  private CellValue newValue;
  private Expression newExpression;

  public CellUpdateRequest(CellCoord coord, CellValue newValue) {
    this.coord = coord;
    this.newValue = newValue;
    this.newExpression = null;
  }

  public CellUpdateRequest(CellCoord coord, Expression newExpression) {
    this.coord = coord;
    this.newExpression = newExpression;
    this.newValue = null;
  }

  @Override
  public void execute() {
    // Get the cell being updated
    CellRepository repository = CellRepository.getInstance();
    Cell cell = repository.getReferenceCell(coord.getRow(), coord.getCol());

    if (newValue != null) {
      updateValue(cell);
    }

    if (newExpression != null) {
      updateExpression(cell);
    }
  }

  private void updateValue(Cell cell) {
    // Update the cells value and notify its observers
    cell.setCellValue(newValue);
    cell.notifyObservers();
  }

  private void updateExpression(Cell cell) {
    CellRepository repository = CellRepository.getInstance();

    // Get the current expression
    Expression currentExpression = cell.getExpression();

    // Get the cells currently being referenced and remove this cell from the
    // observer list
    if (currentExpression != null) {
      ArrayList<Expression> currentCellReferences = getCellReferenceNodes(currentExpression);
      currentCellReferences.stream()
          .map(node -> (CellReference) node)
          .map(CellReference::getReferenceCoords)
          .flatMap(List::stream)
          .map(coord -> repository.getReferenceCell(coord.getRow(), coord.getCol()))
          .forEach(c -> c.removeObserverCell(cell));
    }

    // Get the cells being referenced by the new expression and add this cell to
    // their observer lists
    ArrayList<Expression> newCellReferences = getCellReferenceNodes(newExpression);
    newCellReferences.stream()
        .map(node -> (CellReference) node)
        .map(CellReference::getReferenceCoords)
        .flatMap(List::stream)
        .map(coord -> repository.getReferenceCell(coord.getRow(), coord.getCol()))
        .forEach(c -> c.addObserverCell(cell));

    // Set new expression and notify observers
    cell.setExpression(newExpression);
    cell.notifyObservers();
  }

  private ArrayList<Expression> getCellReferenceNodes(Expression expr) {
    ArrayList<Expression> cellReferences = new ArrayList<>();
    try {
      ArrayList<Expression> operands = expr.getOperands();
      for (Expression operand : operands) {
        cellReferences.addAll(getCellReferenceNodes(operand));
      }
    } catch (UnsupportedOperationException e) {
      // This is a terminal node
      if (expr instanceof CellReference) {
        cellReferences.add(expr);
      }
    }

    return cellReferences;
  }

}
