/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.Token;

public class LeftParenthesisToken extends Token {

  public LeftParenthesisToken() {
    super(TokenCategory.OpenParenthesis);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    throw new UnsupportedOperationException("LeftParenthesisToken is not convertible to an Expression node");
  }

}
