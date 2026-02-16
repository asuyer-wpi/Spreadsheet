/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;

import spreadsheet.Model.Cell.CellValue;

public abstract class ArithmeticOperation extends Operation {

  public ArithmeticOperation(Expression left, Expression right) {
    super(2);
    addOperand(left, right);
  }

  @Override
  public CellValue evaluate() {
    Double left = getOperands().get(0).evaluate().asDouble();
    Double right = getOperands().get(1).evaluate().asDouble();
    if (left == null || right == null) {
      throw new RuntimeException("Operands of an Arithmetic Operation must be convertable to Double");
    }

    return new CellValue(applyOperation(left, right));
  }

  /**
   * Apply this operation to {@code left} and {@code right} operands
   */
  protected abstract Double applyOperation(Double left, Double right);

  /**
   * Returns a string representation of this operand using {@code symbol} as the operand
   * symbol. More precisely, returns the concatenation of the left operand with the symbol
   * and the right operand.
   */
  protected String toStringWithSymbol(String symbol) {
    List<Expression> operands = getOperands();
    Expression left = operands.get(0);
    Expression right = operands.get(1);
    String leftString = left.toString();
    String rightString = right.toString();

    // Surround operands with parenthesis if they are an arithmetic operation
    if (left instanceof ArithmeticOperation) {
      leftString = "(" + leftString + ")";
    }
    if (right instanceof ArithmeticOperation) {
      rightString = "(" + rightString + ")";
    }

    return leftString + " " + symbol + " " + rightString;
  }

}
