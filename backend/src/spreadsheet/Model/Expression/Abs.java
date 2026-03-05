/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

public class Abs extends UnaryOperation {

  public Abs(Expression operand) {
    super(operand);
  }

  @Override
  protected Double applyOperation(Double operand) {
    return Math.abs(operand);
  }

  @Override
  public String toString() {
    Expression operand = getOperands().get(0);
    String operandString = operand.toString();
    return "ABS(" + operandString + ")";
  }
}
