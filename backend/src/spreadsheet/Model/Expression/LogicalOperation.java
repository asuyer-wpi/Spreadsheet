/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;

import spreadsheet.Model.Cell.CellValue;

/**
 * A special type of {@code AggregateOperation} that is guaranteed to return
 * boolean values
 */
public abstract class LogicalOperation extends AggregateOperation {

  public LogicalOperation(Expression... operands) {
    super(operands);
  }

  @Override
  protected CellValue applyOperation(List<CellValue> operandValues) {
    boolean result = test(operandValues);
    return new CellValue(result);
  }

  /**
   * Test this operation against the operand values
   */
  protected abstract boolean test(List<CellValue> operandValues);

}
