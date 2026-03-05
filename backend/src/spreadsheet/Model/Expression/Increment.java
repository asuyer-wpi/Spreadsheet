/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

public class Increment extends UnaryOperation {

  public Increment(Expression operand) {
    super(operand);
  }

  @Override
  protected Double applyOperation(Double operand) {
    return operand + 1;
  }

  @Override
  public String toString() {
    Expression operand = getOperands().get(0);
    String operandString = operand.toString();
    if (operand instanceof ArithmeticOperation) {
      operandString = "(" + operandString + ")";
    }
    return "++" + operandString;
  }
}
