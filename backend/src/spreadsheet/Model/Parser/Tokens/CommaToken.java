/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.Token;

public class CommaToken extends Token {

  public CommaToken() {
    super(TokenCategory.Separator);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    throw new UnsupportedOperationException("CommaToken is not convertible to an Expression node");
  }

}
