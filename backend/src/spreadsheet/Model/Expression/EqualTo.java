/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;

import spreadsheet.Model.Cell.CellValue;

public class EqualTo extends LogicalOperation {

  public EqualTo(Expression left, Expression right) {
    super(left, right);
  }

  @Override
  protected boolean test(List<CellValue> operandValues) {
    CellValue left = operandValues.get(0);
    CellValue right = operandValues.get(1);

    // Comparing booleans: make sure boolean values are the same
    if (left.isBoolean() && right.isBoolean()) {
      return left.isTruthy() == right.isTruthy();
    }

    // Comparing numbers: make sure double values are the same
    if (left.isInteger() || right.isInteger() || (left.isDouble() && right.isDouble())) {
      return left.asDouble().equals(right.asDouble());
    }

    // Otherwise, not equal
    return false;
  }

  @Override
  public String toString() {
    return getOperands().get(0).toString() +  " == " + getOperands().get(1).toString();
  }

}
