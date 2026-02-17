/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;
import java.util.Objects;

import spreadsheet.Model.Cell.CellValue;

public class Sum extends AggregateOperation {

  public Sum(Expression... operands) {
    super(operands);
  }

  @Override
  protected CellValue applyOperation(List<CellValue> operandValues) {
    // Compute sum of non-null cells.
    // Empty cells are converted to 0.
    Double sum = operandValues.stream()
        .mapToDouble(CellValue::asDouble)
        .filter(Objects::nonNull)
        .sum();
    return new CellValue(sum);
  }

  @Override
  public String toString() {
    return toStringWithSymbol("SUM");
  }
}
