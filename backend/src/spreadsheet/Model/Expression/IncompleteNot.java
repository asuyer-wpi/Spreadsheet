/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

public class IncompleteNot extends IncompleteOperation {

  public IncompleteNot() {
    super(1);
  }

  @Override
  public Expression complete(Expression... operands) {
    if (operands.length != 1) {
      throw new RuntimeException("Expected 1 operand to complete NOT operator");
    }
    Expression op = operands[0];
    return new Not(op);
  }

  @Override
  public String toString() {
    return "!";
  }

}
