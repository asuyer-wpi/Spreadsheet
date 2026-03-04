/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.ArrayList;
import java.util.List;

import spreadsheet.Model.CellCoord;
import spreadsheet.Model.Cell.CellValue;

public abstract class ConditionalOperation extends Operation {

  public ConditionalOperation(IncompleteOperation condition, Expression... operands) {
    super(1 + operands.length);
    addOperand(condition);
    addOperand(operands);
  }

  @Override
  public CellValue evaluate() {
    List<Expression> startingOperands = getOperands();
    IncompleteOperation condition = (IncompleteOperation) startingOperands.remove(0);
    List<Expression> allOperands = new ArrayList<>();

    // Expand cell groups as individidual cell references
    for (Expression op : startingOperands) {
      if (op instanceof CellReference) {
        List<CellCoord> referenced = ((CellReference) op).getReferenced();
        for (CellCoord coord : referenced) {
          allOperands.add(new CellReference(coord.toString()));
        }
      } else {
        allOperands.add(op);
      }
    }

    return applyOperation(condition, allOperands);
  }

  /**
   * Applies this operation TODO
   */
  protected abstract CellValue applyOperation(IncompleteOperation condition, List<Expression> operands);

}
