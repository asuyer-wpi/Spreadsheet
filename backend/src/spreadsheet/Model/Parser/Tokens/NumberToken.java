/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Parser.Token;

public class NumberToken extends Token {

  private Number value;

  /**
   * Constructs a token with the numeric value in {@code lexeme}.
   */
  public NumberToken(String lexeme) {
    super(TokenCategory.Number);

    if (lexeme.contains(".")) {
      value = Double.valueOf(lexeme);
    } else {
      value = Integer.valueOf(lexeme);
    }
  }

  @Override
  public Expression asExpression(Expression... operands) {
    if (operands.length > 0) {
      throw new IllegalArgumentException("Number does not have operands");
    }
    return new Terminal(new CellValue(value));
  }

}
