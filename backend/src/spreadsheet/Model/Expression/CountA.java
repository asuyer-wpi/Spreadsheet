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
    // Count all operands including empty ones
    Integer count = operandValues.size();
    return new CellValue(count);
  }

  @Override
  public String toString() {
    return toStringWithSymbol("COUNTA");
  }
}
