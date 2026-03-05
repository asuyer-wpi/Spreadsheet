/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;

import spreadsheet.Model.Cell.CellValue;

public class CountIf extends ConditionalOperation {

  public CountIf(IncompleteOperation condition, Expression... operands) {
    super(condition, operands);
  }

  @Override
  protected CellValue applyOperation(IncompleteOperation condition, List<Expression> operands) {
    Expression[] trueOperands = operands.stream()
        .filter(operand -> {
          Expression completed = condition.complete(operand);
          return completed.evaluate().isTruthy();
        })
        .toArray(Expression[]::new);

    // COUNTIF only counts non-empty cells, so it uses COUNTA
    CountA count = new CountA(trueOperands);
    return count.evaluate();
  }

  @Override
  public String toString() {
    return toStringWithSymbol("COUNTIF");
  }

}
