/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Parser.Token;

public class NumberToken implements Token {

  private final String lexeme;
  private final Number literal;

  public NumberToken(String lexeme) {
    this.lexeme = lexeme;
    literal = lexeme.contains(".") ? Double.valueOf(lexeme) : Integer.valueOf(lexeme);
  }

  @Override
  public String getLexeme() {
    return lexeme;
  }

  @Override
  public Object getLiteral() {
    return literal;
  }

}
