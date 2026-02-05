/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.Objects;

import spreadsheet.Model.Cell.CellValue;

public class Multiplication extends ArithmeticOperation {

  public Multiplication(Expression left, Expression right) {
    super(left, right);
  }

  @Override
  public CellValue evaluate() {
    Double left = getLeft().evaluate().asDouble();
    Double right = getRight().evaluate().asDouble();
    
    if (Objects.isNull(left) || Objects.isNull(right)) {
      throw new RuntimeException("Operands of Multiplication must be convertable to Double");
    }

    return new CellValue(left * right);
  }

}
