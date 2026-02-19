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

    // Try to match the longest substring from the start of the input
    for (int i = input.length(); i >= 1; i--) {
      String lexeme = input.substring(0, i);

      // If this substring matches a token, match it then delete the substring from
      // the input
      if (tokenRegistry.matches(lexeme)) {
        Token token = tokenRegistry.match(lexeme);
        input.delete(0, i);
        return token;
      }
    }

    // If the input did not match any of the tokens, return null
    return null;
  }

}
