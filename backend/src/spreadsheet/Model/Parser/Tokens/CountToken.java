/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Count;
import spreadsheet.Model.Parser.Token;

public class CountToken extends Token {

  public CountToken() {
    super(TokenCategory.FunctionLike);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    return new Count(operands);
  }

}
