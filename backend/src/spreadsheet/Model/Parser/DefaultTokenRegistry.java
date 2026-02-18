/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.HashMap;
import java.util.Map;

public class DefaultTokenRegistry implements TokenRegistry {

  private Map<String, Token> registry;

  public DefaultTokenRegistry() {
    registry = new HashMap<>();
    registry.put("(", new LeftParenthesisToken());
    registry.put(")", new RightParenthesisToken());
    registry.put(",", new CommaToken());
  }

  @Override
  public boolean matches(String lexeme) {
    Token token = registry.get(lexeme);
    return token != null;
  }

  @Override
  public Token match(String lexeme) {
    Token token = registry.get(lexeme);
    if (token == null) {
      throw new RuntimeException("No token matches the lexeme " + lexeme);
    }
    return token;
  }

}
