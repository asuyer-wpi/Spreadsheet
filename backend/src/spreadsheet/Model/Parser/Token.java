/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import spreadsheet.Model.Expression.Expression;

/**
 * Represents a single element of a mathematical expression.
 */
public interface Token {

  public enum TokenCategory {
    /** Number-like, representing a terminal element in an expression */
    Number,

    /** Function-like, having the ability to be invoked */
    FunctionLike,

    /** Represents a separation in a function argument list */
    Separator,

    /** Operator-like, standing in between operands */
    Operator,

    /** Represents an opening parenthesis */
    OpenParenthesis,

    /** Represents an closing parenthesis */
    CloseParenthesis,
  }

  /**
   * For an {@code Operator} token, this property describes what direction the
   * operator is evaluated in when multiple of this operator chained together.
   */
  public enum Associativity {
    None,
    Left,
    Right,
  }

  /**
   * Returns the type of token this is. If this is an {@code Operator} token, then
   * the {@code getAssociativity} must be also overriden.
   */
  TokenCategory getCategory();

  /**
   * If this is an {@code Operator} token, this method returns the
   * {@code Associativity} of the operator.
   * For non operator tokens, this method returns {@code Associativity.None}.
   */
  default Associativity getAssociativity() {
    if (getCategory() == TokenCategory.Operator) {
      throw new IllegalStateException(
          "An Operator token must override `getAssociativity()` to return `Left` or `Right` associativity");
    }

    return Associativity.None;
  }

  /**
   * Returns the numeric precendence of this token, which describes the priority
   * of this token when being evaluated. A higher precedence means that this token
   * should be evaluated earlier that tokens with lower precedence values.
   */
  int getPrecedence();

  /**
   * Converts this token into its associated {@code Expression} node.
   * 
   * @param operands The operands being applied to this {@code Operation}, if any
   */
  Expression asExpression(Expression... operands);

}
