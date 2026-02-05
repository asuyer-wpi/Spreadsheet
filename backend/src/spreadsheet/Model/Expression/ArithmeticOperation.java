/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

public abstract class ArithmeticOperation extends Operation {

  public ArithmeticOperation(Expression left, Expression right) {
    super(2);
    addOperand(left, right);
  }

  protected Expression getLeft() {
    return getOperands().get(0);
  }

  protected Expression getRight() {
    return getOperands().get(1);
  }

}
