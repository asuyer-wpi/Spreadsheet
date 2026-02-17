/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.ArrayList;
import java.util.List;

import spreadsheet.Model.Cell.CellValue;

public abstract class AggregateOperation extends Operation {

  public AggregateOperation(Expression[] operands) {
    super(operands.length);

    // Add all the operands
    for (Expression exp : operands) {
      addOperand(exp);
    }
  }

  @Override
  public CellValue evaluate() {
    List<Expression> startingOperands = getOperands();
    List<CellValue> allOperands = new ArrayList<>();

    // Evaluate each expression operand and expand cell groups
    // (e.g., A1:B3 -> A1, A2, A3, B1, B2, B3)
    for (Expression op : startingOperands) {
      CellValue evaluated = op.evaluate();
      if (evaluated.isList()) {
        evaluated.asList().stream()
            .map(e -> (CellValue) e)
            .forEach(cellValue -> allOperands.add(cellValue));
      } else {
        allOperands.add(evaluated);
      }
    }

    return applyOperation(allOperands);
  }

  /**
   * Apply this operation to the list of operand values {@code operandValues}
   */
  protected abstract CellValue applyOperation(List<CellValue> operandValues);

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
