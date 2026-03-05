/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

import spreadsheet.Model.Expression.Expression;

/**
 * Parses a token stream using the Shunting Yard algorithm.
 */
public class ShuntingYardParser implements Parser {

  private TokenPropertyDefinition properties;
  private ExpressionFactory factory;

  /**
   * A special token used to keep track of the number of operands for a callable
   * operator
   */
  private class ArgCountToken implements Token {
    private Integer count;

    public ArgCountToken(Integer count) {
      this.count = count;
    }

    @Override
    public String getLexeme() {
      return count.toString();
    }

    @Override
    public Object getLiteral() {
      return count;
    }
  }

  public ShuntingYardParser(TokenPropertyDefinition properties, ExpressionFactory factory) {
    this.properties = properties;
    this.factory = factory;
  }

  @Override
  public Expression parse(TokenStream stream) throws ParserException {
    stream = infixToPostfix(stream);
    return postfixToExpression(stream);
    // return null;
  }

  private TokenStream infixToPostfix(TokenStream stream) {
    Deque<Token> operatorDeque = new ArrayDeque<>();
    Deque<Integer> argumentDeque = new ArrayDeque<>();
    TokenStream outputStream = new TokenStream();

    Token token;
    while ((token = stream.pop()) != null) {
      if (properties.isConstant(token)) {
        outputStream.append(token);
      } else if (properties.isCallable(token)) {
        operatorDeque.push(token);
        argumentDeque.push(1);
      } else if (properties.isOperator(token)) {
        Token o2 = operatorDeque.peek(); // operator at the top of the stack (or null)
        while (!operatorDeque.isEmpty()
            && !properties.isOpenParenthesis(o2)
            && (properties.precedence(o2) > properties.precedence(token)
                || (properties.precedence(o2) == properties.precedence(token)
                    && properties.associativity(token) == Associativity.Left))) {
          outputStream.append(operatorDeque.pop());
          o2 = operatorDeque.peek();
        }
        operatorDeque.push(token);
      } else if (properties.isOpenParenthesis(token)) {
        operatorDeque.push(token);
      } else if (properties.isCloseParenthesis(token)) {
        while (!properties.isOpenParenthesis(operatorDeque.peek())) {
          if (operatorDeque.isEmpty()) {
            throw new ParserException("Mismatched parenthesis");
          }
          outputStream.append(operatorDeque.pop());
        }

        // Make sure there is an open parenthesis at the top of the stack
        if (!properties.isOpenParenthesis(operatorDeque.peek())) {
          throw new ParserException("Missing an open parenthesis");
        }
        operatorDeque.pop(); // Pop open parenthesis

        // If the next token in the operator queue is a callable token, then the
        // tokens just popped were the operands
        if (!operatorDeque.isEmpty() && properties.isCallable(operatorDeque.peek())) {
          // Add callable to the output stream
          outputStream.append(operatorDeque.pop());

          // Remember the argument count
          int argCount = argumentDeque.pop();
          outputStream.append(new ArgCountToken(argCount));
        }
      } else if (properties.isSeparator(token)) {
        // Pop operators to output until reaching open parenthesis
        while (!properties.isOpenParenthesis(operatorDeque.peek())) {
          operatorDeque.offer(operatorDeque.pop());
        }

        // Incremement current callable's argument count
        int currentCount = argumentDeque.pop();
        argumentDeque.push(currentCount + 1);
      }
    }

    // Pop remaining operators from the operator stack to output stream
    while (!operatorDeque.isEmpty()) {
      // Make sure there is an open parenthesis at the top of the stack
      if (properties.isOpenParenthesis(operatorDeque.peek())) {
        throw new ParserException("Missing an open parenthesis");
      }
      outputStream.append(operatorDeque.pop());
    }

    return outputStream;
  }

  private Expression postfixToExpression(TokenStream stream) {
    Deque<Expression> exprStack = new ArrayDeque<>();

    Token token;
    while ((token = stream.pop()) != null) {
      if (properties.isConstant(token)) {
        Expression leaf = factory.createLeaf(token);
        exprStack.push(leaf);
      } else {
        // Get the argument count (operators have 2 operands)
        int argCount = properties.isOperator(token) ? 2 : (Integer) stream.pop().getLiteral();
        List<Expression> operands = new ArrayList<>(argCount);

        // Pop expressions from stack into operands
        for (int i = 0; i < argCount; i++) {
          operands.add(exprStack.pop());
        }

        Collections.reverse(operands);

        Expression composite = factory.createComposite(token, operands.toArray(new Expression[0]));
        exprStack.push(composite);
      }
    }

    return exprStack.pop();
  }

}
