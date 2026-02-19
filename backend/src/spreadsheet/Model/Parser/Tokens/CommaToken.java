/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.Token;

public class CommaToken implements Token {

  public CommaToken() {
  }

  @Override
  public TokenCategory getCategory() {
    return TokenCategory.Separator;
  }

  @Override
  public int getPrecedence() {
    return Integer.MAX_VALUE;
  }

  @Override
  public Expression asExpression(Expression... operands) {
    throw new UnsupportedOperationException("CommaToken is not convertible to an Expression node");
  }

}
