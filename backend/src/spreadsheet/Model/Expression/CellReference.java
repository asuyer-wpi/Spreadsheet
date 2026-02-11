/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.ArrayList;
import java.util.List;

import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellValue;

public class CellReference implements Expression {

  private String startCell;
  private String endCell;

  public CellReference(String range) {
    // Make sure the cell range is valid
    String[] parts = range.split(":");
    if (parts.length == 0 || parts.length > 2) {
      throw new IllegalArgumentException("Invalid cell range");
    }

    // Set the start and end of the range
    startCell = parts[0];
    endCell = parts.length == 2 ? parts[1] : parts[0];
  }

  @Override
  public CellValue evaluate() {
    List<Cell> cells;

    // Get the starting and ending row and column numbers
    int startCol = parseCol(startCell);
    int startRow = parseRow(startCell);
    int endCol = parseCol(endCell);
    int endRow = parseRow(endCell);

    // Get the cells from the cell repository in column-row order (e.g., A1, A2, ..., B1, B2, ...)
    cells = new ArrayList<>();
    CellRepository repository = CellRepository.getInstance();
    for (int col = startCol; col <= endCol; col++) {
      for (int row = startRow; row <= endRow; row++) {
        Cell cell = repository.getReferenceCell(row, col);
        cells.add(cell);
      }
    }

    // Get the value of each cell
    List<CellValue> cellValues = cells.stream().map(c -> c.getCellValue()).toList();

    // If there is a single cell, return its value. Otherwise, return a CellValue
    // containing a list of CellValues
    if (cellValues.size() == 1) {
      return cellValues.get(0);
    } else {
      return new CellValue(cellValues);
    }

  }

  @Override
  public void addOperand(Expression... expression) {
    throw new UnsupportedOperationException("CellReference nodes do not have operands");
  }

  @Override
  public ArrayList<Expression> getOperands() {
    throw new UnsupportedOperationException("CellReference nodes do not have operands");
  }

  // Helper functions for parsing single-cell references like "A2"

  /**
   * Returns the columm number corresponding to {@code ref}, where A=1, B=2, ...,
   * AA=27, ...
   */
  private int parseCol(String ref) {
    int col = 0;
    int i = 0;
    while (i < ref.length() && Character.isLetter(ref.charAt(i))) {
      col = col * 26 + (Character.toUpperCase(ref.charAt(i)) - 'A' + 1);
      i++;
    }
    return col;
  }

  /**
   * Returns the row number corresponding to {@code ref}.
   */
  private int parseRow(String ref) {
    int i = 0;
    while (i < ref.length() && Character.isLetter(ref.charAt(i))) {
      i++;
    }
    return Integer.parseInt(ref.substring(i));
  }

}
