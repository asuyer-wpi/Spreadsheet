/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public abstract class UnaryOperation extends Operation {

  public UnaryOperation(Expression operand) {
    super(1);
    addOperand(operand);
  }

  @Override
  public CellValue evaluate() {
    Double operand = getOperands().get(0).evaluate().asDouble();
    if (operand == null) {
      throw new RuntimeException("Operand of a Unary Operation must be convertable to Double");
    }

    return new CellValue(applyOperation(operand));
  }

  /**
   * Apply this operation to the {@code operand}
   */
  protected abstract Double applyOperation(Double operand);
}
