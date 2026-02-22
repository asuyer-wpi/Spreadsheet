/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Parser.Token2;

public class NumberToken2 implements Token2 {

  private String lexeme;
  private Number literal;

  public NumberToken2(String lexeme) {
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
