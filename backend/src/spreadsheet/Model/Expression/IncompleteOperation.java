/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public abstract class IncompleteOperation extends Operation {

  public IncompleteOperation(int requiredOperands, Expression... existingOperands) {
    super(requiredOperands);
    addOperand(existingOperands);
  }

  @Override
  public CellValue evaluate() {
    throw new UnsupportedOperationException("Cannot evaluate an Incomplete Operation");
  }

  /**
   * Completes this operator with the given {@code operands}, returning the
   * equivalent "complete" operator.
   */
  public abstract Expression complete(Expression... operands);

}
