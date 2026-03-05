/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.ArrayList;
import java.util.List;

import spreadsheet.Model.CellCoord;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.CellValue;

public class CellReference implements Expression {

  private List<CellCoord> referenced;
  private String range;

  public CellReference(String range) {
    this.range = range;

    // Make sure the cell range is valid
    String[] parts = range.split(":");
    if (parts.length == 0 || parts.length > 2) {
      throw new IllegalArgumentException("Invalid cell range: must contain 2 parts");
    }

    // Get the top left and bottom right coordinates of the cell range
    CellCoord topLeft = CellCoord.fromString(parts[0]);
    CellCoord bottomRight = CellCoord.fromString(parts.length == 2 ? parts[1] : parts[0]);

    int startCol = topLeft.getCol();
    int startRow = topLeft.getRow();
    int endCol = bottomRight.getCol();
    int endRow = bottomRight.getRow();

    if (endCol < startCol || endRow < startRow) {
      throw new IllegalArgumentException(
          "Invalid cell range: left component must be above and to the left of the right component");
    }

    // Store the coordinates of all the referenced cells
    referenced = new ArrayList<>();
    for (int col = startCol; col <= endCol; col++) {
      for (int row = startRow; row <= endRow; row++) {
        referenced.add(new CellCoord(row, col));
      }
    }
  }

  @Override
  public CellValue evaluate() {
    CellRepository repository = CellRepository.getInstance();

    // Get the value of each referenced cell
    List<CellValue> cellValues = referenced.stream()
        .map(coord -> repository
            .getReferenceCell(coord.getRow(), coord.getCol())
            .getCellValue())
        .toList();

    // If there is only a single reference cell, return it's value. Else, return a
    // CellValue containing a list of CellValue's
    if (cellValues.size() == 1) {
      return cellValues.get(0);
    } else {
      return new CellValue(cellValues);
    }

  }

  public List<CellCoord> getReferenceCoords() {
    return referenced;
  }

  @Override
  public void addOperand(Expression... expression) {
    throw new UnsupportedOperationException("CellReference nodes do not have operands");
  }

  @Override
  public ArrayList<Expression> getOperands() {
    throw new UnsupportedOperationException("CellReference nodes do not have operands");
  }

  @Override
  public String toString() {
    return range;
  }

  public List<CellCoord> getReferenced() {
    return referenced;
  }

}
