/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import spreadsheet.Model.Expression.Expression;

/**
 * Represents a single element of a mathematical expression.
 */
public abstract class Token {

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

  private TokenCategory category;
  private Associativity associativity;
  private int precedence;

  /**
   * Sets this token category, associativity, and precedence, useful for Operator
   * tokens.
   */
  protected Token(TokenCategory category, Associativity associativity, int precedence) {
    this.category = category;
    this.associativity = associativity;
    this.precedence = precedence;
  }

  /**
   * Sets this token category amnd assumes No precedence and max precedence value,
   * useful for non-Operator tokens.
   */
  protected Token(TokenCategory category) {
    if (category == TokenCategory.Operator) {
      throw new IllegalArgumentException("Operator token must specify an associativity and precedence");
    }

    this.category = category;
    this.associativity = Associativity.None;
    this.precedence = Integer.MAX_VALUE;
  }

  /**
   * Returns the type of token this is. If this is an {@code Operator} token, then
   * the {@code getAssociativity} must be also overriden.
   */
  public TokenCategory getCategory() {
    return category;
  }

  /**
   * Returns the {@code Associativity} of this token
   */
  public Associativity getAssociativity() {
    return associativity;
  }

  /**
   * Returns the numeric precendence of this token, which describes the priority
   * of this token when being evaluated. A higher precedence means that this token
   * should be evaluated earlier that tokens with lower precedence values.
   */
  public int getPrecedence() {
    return precedence;
  }

  /**
   * Converts this token into its associated {@code Expression} node.
   * 
   * @param operands The operands being applied to this {@code Operation}, if any
   */
  public abstract Expression asExpression(Expression... operands);

}
