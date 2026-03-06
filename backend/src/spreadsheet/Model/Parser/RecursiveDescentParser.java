/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.ArrayList;
import java.util.List;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Parser.Tokens.CellReferenceToken;
import spreadsheet.Model.Parser.Tokens.IdentifierToken;
import spreadsheet.Model.Parser.Tokens.NumberToken;
import spreadsheet.Model.Parser.Tokens.OperatorToken;
import spreadsheet.Model.Parser.Tokens.SeparatorToken;

/**
 * Parses a token stream using a recursive descent strategy.
 *
 * Highly inspired by: https://craftinginterpreters.com/parsing-expressions.html
 */
public class RecursiveDescentParser implements Parser {

  private TokenStream stream;
  private Token previous;

  private ExpressionFactory factory;

  public RecursiveDescentParser(ExpressionFactory factory) {
    this.factory = factory;
  }

  @Override
  public Expression parse(TokenStream stream) throws ParserException {
    this.stream = stream;
    this.previous = null;
    Expression result = expression();

    // If stream is nonempty, syntax error
    if (stream.peek() != null) {
      throw new ParserException("Unexpected token: '" + stream.pop().getLexeme() + "'");
    }

    return result;
  }

  // Grammar rule functions

  private Expression expression() {
    return logical();
  }

  private Expression logical() {
    Expression expr = equality();

    while (match("&&", "||")) {
      Token operator = previous;
      Expression right = equality();
      if (right == null) {
        // Incomplete expression
        expr = factory.createComposite(operator, new Expression[] { expr });
      } else {
        expr = factory.createComposite(operator, new Expression[] { expr, right });
      }
    }

    return expr;
  }

  private Expression equality() {
    Expression expr = comparison();

    while (match("!=", "==")) {
      Token operator = previous;
      Expression right = comparison();
      if (right == null) {
        // Incomplete expression
        expr = factory.createComposite(operator, new Expression[] { expr });
      } else {
        expr = factory.createComposite(operator, new Expression[] { expr, right });
      }
    }

    return expr;
  }

  private Expression comparison() {
    Expression expr = term();

    while (match(">", "<", ">=", "<=")) {
      Token operator = previous;
      Expression right = term();
      if (right == null) {
        // Incomplete expression
        expr = factory.createComposite(operator, new Expression[] { expr });
      } else {
        expr = factory.createComposite(operator, new Expression[] { expr, right });
      }
    }

    return expr;
  }

  private Expression term() {
    Expression expr = factor();

    while (match("+", "-")) {
      Token operator = previous;
      Expression right = factor();
      if (right == null) {
        throw new ParserException("Expected token after '" + operator.getLexeme() + "'");
      }
      expr = factory.createComposite(operator, new Expression[] { expr, right });
    }

    return expr;
  }

  private Expression factor() {
    Expression expr = unary();

    while (match("*", "/")) {
      Token operator = previous;
      Expression right = unary();
      if (right == null) {
        throw new ParserException("Expected token after '" + operator.getLexeme() + "'");
      }
      expr = factory.createComposite(operator, new Expression[] { expr, right });
    }

    return expr;
  }

  private Expression unary() {
    if (match("--", "++", "!")) {
      Token operator = previous;
      Expression operand = unary();
      if (operand == null && !operator.getLexeme().equals("!")) {
        throw new ParserException("Expected token after '" + operator.getLexeme() + "'");
      } else if (operand == null && operator.getLexeme().equals("!")) {
        return factory.createComposite(operator, new Expression[0]);
      } else {
        return factory.createComposite(operator, new Expression[] { operand });
      }
    }

    return primary();
  }

  private Expression primary() {
    if (stream.peek() == null) {
      return null;
    }

    if (match("TRUE", "FALSE") || matchNumber() || matchCellReference()) {
      return factory.createLeaf(previous);
    }

    if (matchIdentifier()) {
      return functionCall();
    }

    if (match("(")) {
      Expression expr = expression();
      consume(")", "Expected ')' after expression");

      // Handle an edge case where a negative number appears after closed parenthesis:
      // ...) -2 
      // This should be treated as the minus operation, not as a negative number
      if (stream.peek() instanceof NumberToken && (Double) stream.peek().getLiteral() < 0) {
        OperatorToken minus = new OperatorToken("-");
        // Trim leading "-" from the lexeme
        NumberToken positiveNum = new NumberToken(stream.pop().getLexeme().substring(1));
        Expression positiveNumNode = factory.createLeaf(positiveNum);
        expr = factory.createComposite(minus, expr, positiveNumNode);
      }
      return expr;
    }

    if (matchOperator()) {
      throw new ParserException("Unexpected token: '" + previous.getLexeme() + "'");
    }

    return null;
  }

  private Expression functionCall() {
    Token identifier = previous;
    consume("(", "Expected '(' after token: '" + identifier.getLexeme() + "'");

    // Match operands separated by comma
    List<Expression> operands = new ArrayList<>();
    do {
      operands.add(expression());
    } while (matchSeparator());

    consume(")", "Expected ')' to close function argument list");
    return factory.createComposite(identifier, operands.toArray(new Expression[0]));
  }

  // Helper functions

  /**
   * Attempts to match the token at the front of the stream with one of the
   * {@code lexemes}. If there is a match, the token is popped and stored in the
   * {@code previous} member variable and true is returned. Otherwise, false is
   * returned.
   */
  private boolean match(String... lexemes) {
    for (String lexeme : lexemes) {
      if (check(lexeme)) {
        previous = stream.pop();
        return true;
      }
    }
    return false;
  }

  /**
   * Returns true if the token at the front of the stream has lexeme matching
   * {@code lexeme}.
   */
  private boolean check(String lexeme) {
    Token token = stream.peek();
    if (token == null)
      return false;
    return token.getLexeme().equals(lexeme);
  }

  /**
   * Returns true if the token at the front of the stream is a separator.
   */
  private boolean checkSeparator() {
    Token token = stream.peek();
    return token != null && token instanceof SeparatorToken;
  }

  /**
   * Attempts to match a number token at the front of the stream. If there is a
   * match, that token is popped from the stream and true is returned. Otherwise,
   * false is returned.
   */
  private boolean matchNumber() {
    Token token = stream.peek();
    if (token != null && token instanceof NumberToken) {
      previous = stream.pop();
      return true;
    }
    return false;
  }

  /**
   * Attempts to match a cell reference token at the front of the stream. If there
   * is a match, that token is popped from the stream and true is returned.
   * Otherwise, false is returned.
   */
  private boolean matchCellReference() {
    Token token = stream.peek();
    if (token != null && token instanceof CellReferenceToken) {
      previous = stream.pop();
      return true;
    }
    return false;
  }

  private boolean matchIdentifier() {
    Token token = stream.peek();
    if (token != null && token instanceof IdentifierToken) {
      previous = stream.pop();
      return true;
    }
    return false;
  }

  private boolean matchSeparator() {
    Token token = stream.peek();
    if (token != null && token instanceof SeparatorToken) {
      previous = stream.pop();
      return true;
    }
    return false;
  }

  private boolean matchOperator() {
    Token token = stream.peek();
    if (token != null && token instanceof OperatorToken) {
      previous = stream.pop();
      return true;
    }
    return false;
  }

  /**
   * Consumes the token at the front of the stream the matches the {@code lexeme}.
   * If it doesn't match, throws a {@code ParserException} with
   * {@code errorMessage}.
   */
  private void consume(String lexeme, String errorMessage) {
    previous = stream.pop();
    if (previous == null || !previous.getLexeme().equals(lexeme)) {
      throw new ParserException(errorMessage);
    }
  }

  private Expression notNullOrError(Expression expr) {
    if (expr == null) {
      if (previous == null) {
        // Empty stream: allow
        return null;
      }
      throw new ParserException("Missing token");
    }
    return expr;
  }

}
