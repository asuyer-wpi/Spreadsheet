/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.HashMap;
import java.util.Map;

import spreadsheet.Model.Parser.Tokens.CellReferenceToken;
import spreadsheet.Model.Parser.Tokens.CloseParenthesisToken;
import spreadsheet.Model.Parser.Tokens.IdentifierToken;
import spreadsheet.Model.Parser.Tokens.NumberToken;
import spreadsheet.Model.Parser.Tokens.OpenParenthesisToken;
import spreadsheet.Model.Parser.Tokens.OperatorToken;
import spreadsheet.Model.Parser.Tokens.SeparatorToken;

public class DefaultTokenProperties implements TokenPropertyDefinition {

  private static Map<String, Integer> precedenceMap;
  private static Map<String, Associativity> associativityMap;
  static {
    precedenceMap = new HashMap<>();
    precedenceMap.put("+", 1);
    precedenceMap.put("-", 1);
    precedenceMap.put("*", 2);
    precedenceMap.put("/", 2);
    precedenceMap.put("SUM", 3);
    precedenceMap.put("AVE", 3);
    precedenceMap.put("COUNT", 3);
    precedenceMap.put("COUNTA", 3);
    precedenceMap.put("MAX", 3);

    associativityMap = new HashMap<>();
    associativityMap.put("+", Associativity.Left);
    associativityMap.put("-", Associativity.Left);
    associativityMap.put("*", Associativity.Left);
    associativityMap.put("/", Associativity.Left);
  }

  @Override
  public boolean isConstant(Token token) {
    return (token instanceof NumberToken)
        || (token instanceof CellReferenceToken);
  }

  @Override
  public boolean isOperator(Token token) {
    return token instanceof OperatorToken;
  }

  @Override
  public boolean isOpenParenthesis(Token token) {
    return token instanceof OpenParenthesisToken;
  }

  @Override
  public boolean isCloseParenthesis(Token token) {
    return token instanceof CloseParenthesisToken;
  }

  @Override
  public boolean isSeparator(Token token) {
    return token instanceof SeparatorToken;
  }

  @Override
  public boolean isCallable(Token token) {
    return token instanceof IdentifierToken;
  }

  @Override
  public int precedence(Token token) {
    if (token == null) {
      return 0;
    }

    Integer precedence = precedenceMap.get(token.getLexeme());
    if (precedence == null) {
      return 0;
    }
    return precedence.intValue();
  }

  @Override
  public Associativity associativity(Token token) {
    Associativity associativity = associativityMap.get(token.getLexeme());
    if (associativity == null) {
      return Associativity.None;
    }
    return associativity;
  }

}
