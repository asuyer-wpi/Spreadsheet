/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

/**
 * Converts expression strings into {@code TokenStream}s using maximal munch strategy
 */
public class Lexer2 {

  private TokenGenerator tokenGenerator;

  public Lexer2(TokenGenerator generator) {
    tokenGenerator = generator;
  }

  /**
   * Converts an {@code input} string into a stream of Tokens
   */
  public TokenStream tokenize(String input) {
    // Remove all whitespace from the input
    input = input.replaceAll("\\s+", "");

    Token2 token;
    TokenStream tokenStream = new TokenStream();

    // Go through each character of the input and feed it to the generator
    for (char c : input.toCharArray()) {
      token = tokenGenerator.feed(c);
      if (token != null) {
        tokenStream.append(token);
      }
    }

    // Finally, feed an ETX character to the generator
    token = tokenGenerator.feed('\003');
    if (token != null) {
      tokenStream.append(token);
    }

    return tokenStream;
  }

}
