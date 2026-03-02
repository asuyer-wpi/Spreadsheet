/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;
import java.util.OptionalDouble;

import spreadsheet.Model.Cell.CellValue;

public class Max extends AggregateOperation {

  public Max(Expression... operands) {
    super(operands);
  }

  @Override
  protected CellValue applyOperation(List<CellValue> operandValues) {
    OptionalDouble max = operandValues.stream()
        .filter(e -> !e.isEmpty())
        .mapToDouble(CellValue::asDouble)
        .max();

    if (max.isEmpty()) {
      return new CellValue(null);
    } else {
      return new CellValue(max.getAsDouble());
    }
  }

  @Override
  public String toString() {
    return toStringWithSymbol("MAX");
  }
}
