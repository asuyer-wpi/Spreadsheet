/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;

import spreadsheet.Model.Cell.CellValue;

public class CountA extends AggregateOperation {

  public CountA(Expression... operands) {
    super(operands);
  }

  @Override
  protected CellValue applyOperation(List<CellValue> operandValues) {
    // Count the number of non-empty operands
    Integer count = operandValues.stream()
        .filter(val -> !val.isEmpty())
        .mapToInt(e -> 1)
        .sum();
    return new CellValue(count);
  }

  @Override
  public String toString() {
    return toStringWithSymbol("COUNTA");
  }
}
