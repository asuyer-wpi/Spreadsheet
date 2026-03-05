/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

public class Neg extends UnaryOperation {

  public Neg(Expression operand) {
    super(operand);
  }

  @Override
  protected Double applyOperation(Double operand) {
    return operand * -1;
  }

  @Override
  public String toString() {
    Expression operand = getOperands().get(0);
    String operandString = operand.toString();
    return "NEG(" + operandString + ")";
  }
}
