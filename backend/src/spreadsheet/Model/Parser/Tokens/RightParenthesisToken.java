/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.Token;

public class RightParenthesisToken implements Token {

  public RightParenthesisToken() {
  }

  @Override
  public TokenCategory getCategory() {
    return TokenCategory.CloseParenthesis;
  }

  @Override
  public int getPrecedence() {
    return Integer.MAX_VALUE;
  }

  @Override
  public Expression asExpression(Expression... operands) {
    throw new UnsupportedOperationException("RightParenthesisToken is not convertible to an Expression node");
  }

}
