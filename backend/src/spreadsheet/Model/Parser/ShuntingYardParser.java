/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.ArrayDeque;
import java.util.Deque;

import spreadsheet.Model.Expression.Expression;

public class ShuntingYardParser implements Parser {

  public ShuntingYardParser() {

  }

  @Override
  public Expression parse(TokenStream stream) throws ParserException {
    stream = infixToPostfix(stream);
    return null;
  }

  private TokenStream infixToPostfix(TokenStream stream) {
    Deque<Token> operatorDeque = new ArrayDeque<>();
    Deque<Integer> argumentDeque = new ArrayDeque<>();
    TokenStream outputStream = new TokenStream();

    Token token;
    while ((token = stream.pop()) != null) {
      // if (isConstant(token) || isCellSymbol(token)) {
      // outputStream.append(token);
      // }
    }

    return outputStream;
  }

  private Expression postfixToExpression(TokenStream stream) {
    Deque<Expression> exprStack = new ArrayDeque<>();
    
    return exprStack.pop();
  }

}
