/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

/**
 * Supplies the necessary information about {@code Token}s to the {@code
 * ShuntingYardParser} in order for it to convert a {@code TokenStream}
 * from infix notation to postfix notation.
 */
public interface TokenPropertyDefinition {

  /**
   * Returns true if {@code token} is a constant
   */
  public boolean isConstant(Token token);

  /**
   * Returns true if {@code token} is an operator
   */
  public boolean isOperator(Token token);

  /**
   * Returns true if {@code token} is an opening parenthesis
   */
  public boolean isOpenParenthesis(Token token);

  /**
   * Returns true if {@code token} is a closing parenthesis
   */
  public boolean isCloseParenthesis(Token token);

  /**
   * Returns true if {@code token} is an argument separator for a callable object
   */
  public boolean isSeparator(Token token);

  /**
   * Returns true if {@code token} is a callable object (e.g., function)
   */
  public boolean isCallable(Token token);

  /**
   * Returns the precedence value of the operator {@code token}. This method will
   * only be called if {@code isOperator(token)} is true, so it only needs to
   * return a value for operator tokens.
   */
  public int precedence(Token token);

  /**
   * Returns the associativity of the operator {@code token}. This method will
   * only be called if {@code isOperator(token)} is true, so it only needs to
   * return a value for operator tokens.
   */
  public Associativity associativity(Token token);

}
