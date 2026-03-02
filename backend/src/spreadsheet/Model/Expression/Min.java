/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;
import java.util.OptionalDouble;

import spreadsheet.Model.Cell.CellValue;

public class Min extends AggregateOperation {

  public Min(Expression... operands) {
    super(operands);
  }

  @Override
  protected CellValue applyOperation(List<CellValue> operandValues) {
    OptionalDouble min = operandValues.stream()
        .filter(e -> !e.isEmpty())
        .mapToDouble(CellValue::asDouble)
        .min();

    if (min.isEmpty()) {
      return new CellValue(null);
    } else {
      return new CellValue(min.getAsDouble());
    }
  }

  @Override
  public String toString() {
    return toStringWithSymbol("MIN");
  }
}
