/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.ArrayList;
import java.util.Arrays;

public abstract class Operation implements Expression {

  private ArrayList<Expression> operands;

  public Operation(int operationCount) {
    operands = new ArrayList<>(operationCount);
  }

  @Override
  public void addOperand(Expression... expression) {
    operands.addAll(Arrays.asList(expression));
  }

  @Override
  public ArrayList<Expression> getOperands() {
    return operands;
  }

}
