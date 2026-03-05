/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import spreadsheet.Model.Expression.Expression;

/**
 * This class converts expression strings into {@code Expression} objects. The
 * conversion process consists of two steps: <br>
 * 1. Lexing: Converting a string into a stream of {@code Token}s.<br>
 * 2. Parsing: Converting a {@code Token} stream into an {@code Expression}
 * object.<br>
 *
 * The lexing and parser steps are handled by {@code Lexer} and {@code Parser}
 * objects respectively.
 */
public class ExpressionParser2 {

  private final Lexer lexer;
  private final Parser parser;

  /**
   * Constructs an expression parser using the {@code lexer} and {@code parser}
   * objects. This constructor provides maximum flexibility to the user.
   *
   * @param lexer
   * @param parser
   */
  public ExpressionParser2(Lexer lexer, Parser parser) {
    this.lexer = lexer;
    this.parser = parser;
  }

  /**
   * Constructs a "default" expression parser which supports expressions with any
   * of the predefined token types. In order to support custom defined tokens, you
   * must use the other contructor.
   */
  public ExpressionParser2() {
    this.lexer = new MaximalMunchLexer(new DefaultTokenGenerator());
    // this.parser = new ShuntingYardParser(
    //     new DefaultTokenProperties(),
    //     new DefaultExpressionFactory());
    this.parser = new RecursiveDescentParser(new DefaultExpressionFactory());
  }

  /**
   * The singular public method that is used to convert a raw expression
   * string to an {@code Expression} object.
   *
   * @param rawExpression is the string literal of the expression - EX: "=A1+A2"
   * @return the Expression object
   */
  public Expression convertExpression(String rawExpression) {
    // Remove the = symbol at the start if there is one
    if (rawExpression.startsWith("=")) {
      rawExpression = rawExpression.substring(1);
    }

    TokenStream tokens = lexer.tokenize(rawExpression);
    return parser.parse(tokens);
  }

}
