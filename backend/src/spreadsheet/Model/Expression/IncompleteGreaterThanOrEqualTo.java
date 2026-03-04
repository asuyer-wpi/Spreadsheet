/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

public class IncompleteGreaterThanOrEqualTo extends IncompleteOperation {

  public IncompleteGreaterThanOrEqualTo(Expression left) {
    super(2, left);
  }

  @Override
  public Expression complete(Expression... operands) {
    if (operands.length != 1) {
      throw new RuntimeException("Expected 1 operand to complete >= operator");
    }
    Expression left = getOperands().get(0);
    Expression right = operands[0];
    return new GreaterThanOrEqualTo(left, right);
  }

  @Override
  public String toString() {
    String left = getOperands().get(0).toString();
    return left + " >=";
  }
}
