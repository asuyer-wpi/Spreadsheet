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

import spreadsheet.Model.Parser.Tokens.BooleanToken;
import spreadsheet.Model.Parser.Tokens.CellReferenceToken;
import spreadsheet.Model.Parser.Tokens.CloseParenthesisToken;
import spreadsheet.Model.Parser.Tokens.IdentifierToken;
import spreadsheet.Model.Parser.Tokens.NumberToken;
import spreadsheet.Model.Parser.Tokens.OpenParenthesisToken;
import spreadsheet.Model.Parser.Tokens.OperatorToken;
import spreadsheet.Model.Parser.Tokens.SeparatorToken;

public class DefaultTokenGenerator implements TokenGenerator {

  private record PatternTokenGeneratorPair(String pattern, Function<String, Token> generator) {
  }

  private StringBuilder buffer;
  private boolean lastWasNumber;
  private static List<PatternTokenGeneratorPair> patterns;
  static {
    patterns = new ArrayList<>();

    // Open parenthesis followed by anything
    addPattern("^(\\()(?=.+)", (s) -> new OpenParenthesisToken(s));

    // Closed parenthesis followed by anything
    addPattern("^(\\))(?=.+)", (s) -> new CloseParenthesisToken(s));

    // Number (including decimals and negatives) followed by a non-numeric character
    addPattern("^(-?\\d*\\.?\\d+)(?:[^0-9.])", (s) -> new NumberToken(s));

    // One of *,/,&&,||,++,-- followed by anything
    addPattern("^(?:([\\*\\/]|&{2}|\\|{2}|\\+{2}|\\-{2})(?=.+))", (s) -> new OperatorToken(s));

    // - followed by a non-numeric and non-minus character
    // (- followed by number should match a negative number)
    // (- followed by - should match -- decrement operator)
    addPattern("^(\\-)(?=[^0-9.\\-])", (s) -> new OperatorToken(s));

    // + followed by anything except for + (since ++ matches increment operator)
    addPattern("^(\\+)(?=[^\\+])", (s) -> new OperatorToken(s));

    // One of >,<,! followed by anything except = (since that would match with >=
    // or <= or !=)
    addPattern("^([><!])(?=[^=])", (s) -> new OperatorToken(s));

    // One of ==,!=,<,>,<=,>= followed by anything
    addPattern("^(={2}|!=|>=|<=)(?=.+)", (s) -> new OperatorToken(s));

    // Cell range (e.g., A1:B4) followed by a non-numeric character.
    addPattern("^([A-Za-z]+\\d+:[A-Za-z]+\\d+)(?=[^0-9.])", (s) -> new CellReferenceToken(s));

    // Single cell reference (e.g., A2, AB44) followed by a non-numeric character
    // that is not ':' since that would indicate a cell group
    addPattern("^([A-Za-z]+\\d+)(?=[^0-9.:])", (s) -> new CellReferenceToken(s));

    // Boolean: TRUE or FALSE followed by a non-alphanumeric character
    addPattern("^(TRUE|FALSE)(?=[^a-zA-Z0-9])", (s) -> new BooleanToken(s));

    // Identifier contains only letters and is followed by non-alphanumeric
    // character
    addPattern("^([a-zA-Z]+)(?=[^a-zA-Z0-9])", (s) -> new IdentifierToken(s));

    // Comma followed by anything
    addPattern("^(,)(?=.+)", (s) -> new SeparatorToken(s));
  }

  public DefaultTokenGenerator() {
    buffer = new StringBuilder();
    lastWasNumber = false;
  }

  @Override
  public Token feed(char c) {
    buffer.append(c);

    // Special case: a minus sign after a number should be parsed as a minus
    // operator
    if (buffer.charAt(0) == '-' && lastWasNumber) {
      buffer.delete(0, 1);
      lastWasNumber = false;
      return new OperatorToken("-");
    }

    // Check if the current buffer matches any of the patterns
    String currentBuffer = buffer.toString();
    for (PatternTokenGeneratorPair pair : patterns) {
      Pattern pattern = Pattern.compile(pair.pattern());
      Matcher matcher = pattern.matcher(currentBuffer);

      // If this pattern matches, then remove the lexeme from the start of the buffer
      // and construct the appropriate token
      if (matcher.find()) {
        String matched = matcher.group(1);
        if (matched == null) {
          // Some patterns have a second capture group, use that instead
          matched = matcher.group(2);
        }

        // Delete the lexeme from the start of the buffer
        buffer.delete(0, matched.length());

        // Apply the generator function to return the appropriate token
        Token token = pair.generator().apply(matched);

        // Remember if this was a number token
        lastWasNumber = token instanceof NumberToken;
        return token;
      }

    }

    return null;
  }

  @Override
  public void reset() {
    buffer = new StringBuilder();
    lastWasNumber = false;
  }

  private static void addPattern(String regex, Function<String, Token> generator) {
    patterns.add(new PatternTokenGeneratorPair(regex, generator));
  }

}
