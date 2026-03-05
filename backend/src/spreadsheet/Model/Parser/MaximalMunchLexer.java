/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

/**
 * Converts expression strings into {@code TokenStream}s using maximal munch strategy
 */
public class MaximalMunchLexer implements Lexer {

  private TokenGenerator tokenGenerator;

  public MaximalMunchLexer(TokenGenerator generator) {
    tokenGenerator = generator;
  }

  @Override
  public TokenStream tokenize(String input) {
    // Remove all whitespace from the input
    input = input.replaceAll("\\s+", "");

    Token token;
    TokenStream tokenStream = new TokenStream();
    tokenGenerator.reset();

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
