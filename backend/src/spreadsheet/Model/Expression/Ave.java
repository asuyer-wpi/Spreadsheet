/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;
import java.util.OptionalDouble;

import spreadsheet.Model.Cell.CellValue;

public class Ave extends AggregateOperation {

  public Ave(Expression... operands) {
    super(operands);
  }

  @Override
  protected CellValue applyOperation(List<CellValue> operandValues) {
    // Compute average of non-null cells
    OptionalDouble avg = operandValues.stream()
        .filter(val -> !val.isEmpty())
        .mapToDouble(CellValue::asDouble)
        .average();

    // If empty, that means that all the cell values were empty
    if (avg.isEmpty()) {
      throw new RuntimeException("Cannot apply Ave over range without any values");
    }

    return new CellValue(avg.getAsDouble());
  }

  @Override
  public String toString() {
    return toStringWithSymbol("AVE");
  }
}
