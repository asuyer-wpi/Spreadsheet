/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

public class Subtraction extends ArithmeticOperation {

  public Subtraction(Expression left, Expression right) {
    super(left, right);
  }

  @Override
  protected Double applyOperation(Double left, Double right) {
    return left - right;
  }

  @Override
  public String toString() {
    return toStringWithSymbol("-");
  }
}
