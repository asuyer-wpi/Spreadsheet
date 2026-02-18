/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

public class Lexer {

  private TokenRegistry tokenRegistry;

  public Lexer(TokenRegistry tokenRegistry) {
    this.tokenRegistry = tokenRegistry;
  }

  /**
   * Lexes the longest matching token from the start of {@code input} ignoring
   * leading whitespace. The lexeme is removed from the start of {@code input} and
   * the corresponding {@code Token} is returned. If the start of {@code input}
   * doesn't match any known tokens, or it is empty, then {@code input} is not
   * modified and {@code null} is returned.
   */
  public Token tokenizeNext(StringBuilder input) {
    // Remove leading whitespace
    while (input.length() > 0 && Character.isWhitespace(input.charAt(0))) {
      input.deleteCharAt(0);
    }

    // Return null for empty input
    if (input.length() == 0) {
      return null;
    }

    // Get the first character of the input
    char lexeme = input.charAt(0);

    // Check if the lexeme doesn't match any token
    if (!tokenRegistry.matches(String.valueOf(lexeme))) {
      return null;
    }

    // Match the token and return it
    Token token = tokenRegistry.match(String.valueOf(lexeme));
    input.deleteCharAt(0);

    return token;
  }

}
