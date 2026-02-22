/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import spreadsheet.Model.Parser.Tokens.CloseParenthesisToken;
import spreadsheet.Model.Parser.Tokens.OpenParenthesisToken;
import spreadsheet.Model.Parser.Tokens.OperatorToken;

public class DefaultTokenGenerator implements TokenGenerator {

  private record PatternTokenGeneratorPair(String patternBody, Function<String, Token2> generator) {
  }

  private StringBuilder buffer;
  private static List<PatternTokenGeneratorPair> patterns;
  static {
    patterns = new ArrayList<>();

    // Patterns earlier in the list will be matched first
    patterns.add(new PatternTokenGeneratorPair("\\(", (s) -> new OpenParenthesisToken(s)));
    patterns.add(new PatternTokenGeneratorPair("\\)", (s) -> new CloseParenthesisToken(s)));
    patterns.add(new PatternTokenGeneratorPair("[\\+\\-*\\/]", (s) -> new OperatorToken(s)));
    // patterns.add(new PatternTokenGeneratorPair("-?\\d*\\.?\\d+", (s) -> new
    // NumberToken(s)));
  }

  public DefaultTokenGenerator() {
    buffer = new StringBuilder();
  }

  @Override
  public Token2 feed(char c) {
    buffer.append(c);

    // Check if the current buffer contains a ready token at the beginning
    String currentBuffer = buffer.toString();
    for (PatternTokenGeneratorPair pair : patterns) {
      String patternBody = pair.patternBody();
      // Pattern to match a string starting with `patternBody` and containing
      // characters after
      Pattern pattern = Pattern.compile("^(" + patternBody + ")(?=.+)");
      Matcher matcher = pattern.matcher(currentBuffer);

      // If this pattern matches, then remove the lexeme from the start of the buffer
      // and construct the appropriate token
      if (matcher.find()) {
        String matched = matcher.group(1);
        buffer.delete(0, matched.length());

        // Apply the generator function to return the appropriate token
        return pair.generator().apply(matched);
      }

    }

    return null;
  }

}
