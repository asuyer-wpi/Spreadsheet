/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

/**
 * Generates {@code Token}s from a stream of input characters using a maximal
 * munch strategy
 */
public interface TokenGenerator {

  /**
   * Consumes an input character {@code c} and returns a {@code Token} if
   * {@code c} is the beginning of a new token. In other words, if the characters
   * passed immediately before {@code c} form a token, then that token is
   * returned. Otherwise, {@code null} is returned. <br>
   * <br>
   * 
   * To signify the end of an input stream, pass an End-Of-Text character ('\003')
   * as the input. This will return attempt to return the current token if it
   * matches anything.
   */
  public Token feed(char c);

  /**
   * Resets the state of this token generator so that it can start generating
   * tokens again from the beginining
   */
  public void reset();

}
