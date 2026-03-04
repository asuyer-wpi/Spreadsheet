/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

public class IncompleteOr extends IncompleteOperation {

  public IncompleteOr(Expression left) {
    super(2, left);
  }

  @Override
  public Expression complete(Expression... operands) {
    if (operands.length != 1) {
      throw new RuntimeException("Expected 1 operand to complete OR operator");
    }
    Expression left = getOperands().get(0);
    Expression right = operands[0];
    return new Or(left, right);
  }

  @Override
  public String toString() {
    String left = getOperands().get(0).toString();
    return left + " ||";
  }

}
