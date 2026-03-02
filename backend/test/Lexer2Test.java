/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import spreadsheet.Model.Parser.DefaultTokenGenerator;
import spreadsheet.Model.Parser.Lexer;
import spreadsheet.Model.Parser.MaximalMunchLexer;
import spreadsheet.Model.Parser.Token;
import spreadsheet.Model.Parser.TokenStream;
import spreadsheet.Model.Parser.Tokens.*;

@TestInstance(Lifecycle.PER_CLASS)
public class Lexer2Test {

  private Lexer lexer;

  @BeforeAll
  public void init() {
    lexer = new MaximalMunchLexer(new DefaultTokenGenerator());
  }

  @Test
  public void empty() {
    // Empty string should not populate the stream
    TokenStream stream = lexer.tokenize("");
    assertNull(stream.peek());
  }

  @Test
  public void justWhitespace() {
    // String with just whitespace should not populate the stream
    TokenStream stream = lexer.tokenize("    \t");
    assertNull(stream.peek());
  }

  @Test
  public void unknown1CharToken() {
    // Input with a single invalid character should not populate the stream
    TokenStream stream = lexer.tokenize("$");
    assertNull(stream.peek());
  }

  // BEGIN: Tests for each of the different tokens

  @Test
  public void allTheOperators() {
    TokenStream stream = lexer.tokenize("+-/*");
    assertEquals(OperatorToken.class, stream.pop().getClass());
    assertEquals(OperatorToken.class, stream.pop().getClass());
    assertEquals(OperatorToken.class, stream.pop().getClass());
    assertEquals(OperatorToken.class, stream.pop().getClass());
    assertNull(stream.peek());
  }

  @Test
  public void parenthesisTokens() {
    TokenStream stream = lexer.tokenize("(()()");
    assertEquals(OpenParenthesisToken.class, stream.pop().getClass());
    assertEquals(OpenParenthesisToken.class, stream.pop().getClass());
    assertEquals(CloseParenthesisToken.class, stream.pop().getClass());
    assertEquals(OpenParenthesisToken.class, stream.pop().getClass());
    assertEquals(CloseParenthesisToken.class, stream.pop().getClass());
    assertNull(stream.peek());
  }

  @Test
  public void numbersWithSeparators() {
    TokenStream stream = lexer.tokenize("12, -43, 0.34, -0.1, -.4");
    assertEquals(NumberToken.class, stream.pop().getClass());
    assertEquals(SeparatorToken.class, stream.pop().getClass());
    assertEquals(NumberToken.class, stream.pop().getClass());
    assertEquals(SeparatorToken.class, stream.pop().getClass());
    assertEquals(NumberToken.class, stream.pop().getClass());
    assertEquals(SeparatorToken.class, stream.pop().getClass());
    assertEquals(NumberToken.class, stream.pop().getClass());
    assertEquals(SeparatorToken.class, stream.pop().getClass());
    assertEquals(NumberToken.class, stream.pop().getClass());
    assertNull(stream.peek());
  }

  @Test
  public void cellRange() {
    // Should be C1:D4 and not just C1
    TokenStream stream = lexer.tokenize("C1:D4");
    Token token = stream.pop();
    assertInstanceOf(CellReferenceToken.class, token);
    assertEquals("C1:D4", token.getLexeme());
    assertNull(stream.peek());
  }

}
