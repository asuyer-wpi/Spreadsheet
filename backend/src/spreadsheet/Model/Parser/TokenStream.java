/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * A first-in-first-out stream of {@code Token}s
 */
public class TokenStream {

  private Queue<Token> tokens;

  public TokenStream() {
    tokens = new ArrayDeque<>();
  }

  /**
   * Appends {@code token} to the end of the stream
   */
  public void append(Token token) {
    tokens.add(token);
  }

  /**
   * Returns, but does not remove, the token at the start of the stream. Returns
   * null if the stream is empty
   */
  public Token peek() {
    return tokens.peek();
  }

  /**
   * Removes and returns the token at the start of the stream. Returns null of the
   * stream is empty.
   */
  public Token pop() {
    return tokens.poll();
  }

}
