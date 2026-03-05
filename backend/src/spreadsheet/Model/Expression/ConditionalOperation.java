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
    IncompleteOperation condition = (IncompleteOperation) startingOperands.get(0);
    List<Expression> allOperands = new ArrayList<>();

    // Expand cell groups as individidual cell references
    for (int i = 1; i < startingOperands.size(); i++) {
      Expression op = startingOperands.get(i);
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

  /**
   * Returns a string representation of this operation using {@code symbol} as the
   * identifier for this operation.
   */
  protected String toStringWithSymbol(String symbol) {
    List<Expression> operands = getOperands();
    List<String> operandStrings = operands.stream().map(op -> op.toString()).toList();
    String operandList = String.join(", ", operandStrings);
    return symbol + "(" + operandList + ")";
  }
}
