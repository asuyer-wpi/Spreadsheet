/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;

import spreadsheet.Model.Cell.CellValue;

public class Not extends LogicalOperation {

  public Not(Expression operand) {
    super(operand);
  }

  @Override
  protected boolean test(List<CellValue> operandValues) {
    return !operandValues.get(0).isTruthy();
  }

  @Override
  public String toString() {
    return "!(" + getOperands().get(0).toString() + ")";
  }

}
