/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;

import spreadsheet.Model.Cell.CellValue;

public class Median extends AggregateOperation {

  public Median(Expression... operands) {
    super(operands);
  }

  @Override
  protected CellValue applyOperation(List<CellValue> operandValues) {
    double[] sortedOperands = operandValues.stream()
        .filter(e -> !e.isEmpty())
        .mapToDouble(CellValue::asDouble)
        .sorted()
        .toArray();

    int midIndex = sortedOperands.length / 2;
    if (sortedOperands.length == 0) {
      return new CellValue(null);
    } else if (sortedOperands.length % 2 == 0) {
      // Return average of the 2 middle elements
      double median = (sortedOperands[midIndex - 1] + sortedOperands[midIndex]) / 2.0;
      return new CellValue(median);
    } else {
      return new CellValue(sortedOperands[midIndex]);
    }
  }

  @Override
  public String toString() {
    return toStringWithSymbol("MEDIAN");
  }
}
