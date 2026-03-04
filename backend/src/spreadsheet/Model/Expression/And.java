/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;

import spreadsheet.Model.Cell.CellValue;

public class And extends LogicalOperation {

  public And(Expression left, Expression right) {
    super(left, right);
  }

  @Override
  protected boolean test(List<CellValue> operandValues) {
    return operandValues.get(0).isTruthy() && operandValues.get(1).isTruthy();
  }

  @Override
  public String toString() {
    return getOperands().get(0).toString() +  " && " + getOperands().get(1).toString();
  }

}
