/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.Token;

public class RightParenthesisToken extends Token {

  public RightParenthesisToken() {
    super(TokenCategory.CloseParenthesis);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    throw new UnsupportedOperationException("RightParenthesisToken is not convertible to an Expression node");
  }

}
