/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.regex.Pattern;

import spreadsheet.Model.Parser.Tokens.*;

public class DefaultTokenRegistry implements TokenRegistry {

  private record PatternTokenPair(Pattern pattern, Function<String, Token> token) {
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
    patternRegistry.add(new PatternTokenPair(Pattern.compile("\\("), s -> new LeftParenthesisToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("\\)"), s -> new RightParenthesisToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile(","), s -> new CommaToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("\\+"), s -> new PlusToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("-"), s -> new MinusToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("\\*"), s -> new StarToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("/"), s -> new SlashToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("SUM"), s -> new SumToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("COUNT"), s -> new CountToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("COUNTA"), s -> new CountAToken()));
    patternRegistry.add(new PatternTokenPair(Pattern.compile("AVE"), s -> new AveToken()));
    patternRegistry
        .add(new PatternTokenPair(Pattern.compile("-?\\d*\\.?\\d+"), s -> new NumberToken(s)));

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
        .map(e -> e.token().apply(lexeme))
        .findFirst()
        .orElseThrow(() -> new RuntimeException("No token matches the lexeme " + lexeme));

    return matchedToken;

  }

}
