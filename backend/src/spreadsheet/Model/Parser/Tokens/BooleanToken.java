/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Parser.Token;

public class BooleanToken implements Token {

  private final String lexeme;
  private final boolean literal;

  public BooleanToken(String lexeme) {
    this.lexeme = lexeme;
    literal = Boolean.valueOf(lexeme);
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
