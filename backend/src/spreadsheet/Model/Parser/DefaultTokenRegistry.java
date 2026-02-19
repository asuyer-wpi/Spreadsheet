/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;
import java.util.regex.Pattern;

import spreadsheet.Model.Parser.Tokens.*;

public class DefaultTokenRegistry implements TokenRegistry {

  private record PatternTokenPair(Pattern pattern, Supplier<Token> token) {
    /**
     * Returns the length of this patterns string representation
     */
    public int patternLength() {
      return pattern.toString().length();
    }
  }

  private List<PatternTokenPair> patternRegistry;

  public DefaultTokenRegistry() {
    patternRegistry = new ArrayList<>();
    patternRegistry.add(new PatternTokenPair(Pattern.compile("\\("), () -> new LeftParenthesisToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("\\)"), () -> new RightParenthesisToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile(","), () -> new CommaToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("\\+"), () -> new PlusToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("-"), () -> new MinusToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("\\*"), () -> new StarToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("/"), () -> new SlashToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("SUM"), () -> new SumToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("COUNT"), () -> new CountToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("COUNTA"), () -> new CountAToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("AVE"), () -> new AveToken()));

    // Sort the patterns from longest pattern to shortest
    patternRegistry = patternRegistry.stream()
        .sorted(Comparator.comparing(PatternTokenPair::patternLength).reversed())
        .toList();
  }

  @Override
  public boolean matches(String lexeme) {
    return patternRegistry.stream()
        .filter(e -> e.pattern().matcher(lexeme).matches())
        .map(e -> e.token())
        .findFirst()
        .isPresent();
  }

  @Override
  public Token match(String lexeme) {
    // Filter to the first matching token (which will be the longest one)
    Token matchedToken = patternRegistry.stream()
        .filter(e -> e.pattern().matcher(lexeme).matches())
        .map(e -> e.token().get())
        .findFirst()
        .orElseThrow(() -> new RuntimeException("No token matches the lexeme " + lexeme));

    return matchedToken;

  }

}
