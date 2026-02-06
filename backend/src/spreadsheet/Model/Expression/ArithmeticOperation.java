/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.Objects;

public abstract class ArithmeticOperation extends Operation {

  public ArithmeticOperation(Expression left, Expression right) {
    super(2);
    addOperand(left, right);
  }

  /**
   * Evaluates the left operand of this Operation and returns the value. If the left operand fails
   * to evaluate, throws a runtime exception.
   */
  protected Double evaluateLeft() {
    Double val = getOperands().get(0).evaluate().asDouble();
    if (Objects.isNull(val)) {
      throw new RuntimeException("Operands of an Arithmetic Operation must be convertable to Double");
    }
    return val;
  }

  /**
   * Evaluates the right operand of this Operation and returns the value. If the right operand fails
   * to evaluate, throws a runtime exception.
   */
  protected Double evaluateRight() {
    Double val = getOperands().get(1).evaluate().asDouble();
    if (Objects.isNull(val)) {
      throw new RuntimeException("Operands of an Arithmetic Operation must be convertable to Double");
    }
    return val;
  }

}
