/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public class Multiplication extends ArithmeticOperation {

  public Multiplication(Expression left, Expression right) {
    super(left, right);
  }

  @Override
  public CellValue evaluate() {
    Double left = evaluateLeft();
    Double right = evaluateRight();

    return new CellValue(left * right);
  }

}
