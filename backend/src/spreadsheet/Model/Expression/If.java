/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public class If extends Operation {

  public If(Expression condition, Expression ifTrue, Expression ifFalse) {
    super(3);
    addOperand(condition);
    addOperand(ifTrue);
    addOperand(ifFalse);
  }

  @Override
  public CellValue evaluate() {
    CellValue condition = getOperands().get(0).evaluate();
    if (condition.isTruthy()) {
      return getOperands().get(1).evaluate();
    } else {
      return getOperands().get(2).evaluate();
    }
  }

  @Override
  public String toString() {
    return "IF("
        + getOperands().get(0).toString() + ", "
        + getOperands().get(1).toString() + ", "
        + getOperands().get(2).toString() + ")";
  }
}
