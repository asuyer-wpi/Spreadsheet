/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.Parser.DefaultTokenRegistry;
import spreadsheet.Model.Parser.Lexer;
import spreadsheet.Model.Parser.Token;
import spreadsheet.Model.Parser.Tokens.*;


public class LexerTest {

  private Lexer lexer;

  @BeforeEach
  public void setup() {
    lexer = new Lexer(new DefaultTokenRegistry());
  }

  @Test
  public void unknown1CharToken() {
    // Unknown token should return null
    StringBuilder raw = new StringBuilder("$");
    Token token = lexer.tokenizeNext(raw);
    assertNull(token);
    assertEquals(1, raw.length());
  }

  @Test
  public void empty() {
    StringBuilder raw = new StringBuilder("");
    Token token = lexer.tokenizeNext(raw);
    assertNull(token);
    assertEquals(0, raw.length());
  }

  @Test
  public void justWhitespace() {
    StringBuilder raw = new StringBuilder("  \t");
    Token token = lexer.tokenizeNext(raw);
    assertNull(token);
    assertEquals(0, raw.length());
  }

  // BEGIN: Tests for each of the different tokens

  @Test
  public void leftParenthesis() {
    StringBuilder raw = new StringBuilder("(");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof LeftParenthesisToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void rightParenthesis() {
    StringBuilder raw = new StringBuilder(")");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof RightParenthesisToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void comma() {
    StringBuilder raw = new StringBuilder(",");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof CommaToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void plus() {
    StringBuilder raw = new StringBuilder("+");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof PlusToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void minus() {
    StringBuilder raw = new StringBuilder("-");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof MinusToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void star() {
    StringBuilder raw = new StringBuilder("*");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof StarToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void slash() {
    StringBuilder raw = new StringBuilder("/");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof SlashToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void sum() {
    StringBuilder raw = new StringBuilder("SUM");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof SumToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void count() {
    StringBuilder raw = new StringBuilder("COUNT");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof CountToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void counta() {
    StringBuilder raw = new StringBuilder("COUNTA");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof CountAToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void ave() {
    StringBuilder raw = new StringBuilder("AVE");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof AveToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void numberOneDigitInteger() {
    StringBuilder raw = new StringBuilder("1");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof NumberToken);
    assertTrue(raw.isEmpty());
    assertEquals(1, token.asExpression().evaluate().asDouble());
  }


  @Test
  public void numberMultiDigitInteger() {
    StringBuilder raw = new StringBuilder("1234");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof NumberToken);
    assertTrue(raw.isEmpty());
    assertEquals(1234, token.asExpression().evaluate().asDouble());
  }

  @Test
  public void numberDecimal() {
    StringBuilder raw = new StringBuilder("1.23");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof NumberToken);
    assertTrue(raw.isEmpty());
    assertEquals(1.23, token.asExpression().evaluate().asDouble());
  }

  @Test
  public void numberDecimalWithoutDigitBeforePoint() {
    StringBuilder raw = new StringBuilder(".123");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof NumberToken);
    assertTrue(raw.isEmpty());
    assertEquals(0.123, token.asExpression().evaluate().asDouble());
  }

  // END: Tests for each of the different tokens

  @Test
  public void commaWithLeadingWhitespace() {
    StringBuilder raw = new StringBuilder("    ,");
    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof CommaToken);
    assertTrue(raw.isEmpty());
  }

  @Test
  public void multipleOneCharacterTokens() {
    StringBuilder raw = new StringBuilder(",,)(");

    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof CommaToken);
    assertEquals(3, raw.length());

    token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof CommaToken);
    assertEquals(2, raw.length());

    token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof RightParenthesisToken);
    assertEquals(1, raw.length());

    token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof LeftParenthesisToken);
    assertEquals(0, raw.length());

    // No more tokens: return null
    token = lexer.tokenizeNext(raw);
    assertNull(token);
    assertEquals(0, raw.length());
  }

  @Test
  public void multipleOneCharacterTokensWithWhitespacee() {
    StringBuilder raw = new StringBuilder("   ,  ,) (  ");

    Token token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof CommaToken);
    assertEquals(8, raw.length());

    token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof CommaToken);
    assertEquals(5, raw.length());

    token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof RightParenthesisToken);
    assertEquals(4, raw.length());

    token = lexer.tokenizeNext(raw);
    assertTrue(token instanceof LeftParenthesisToken);
    assertEquals(2, raw.length());

    // No more tokens: return null
    token = lexer.tokenizeNext(raw);
    assertNull(token);
    assertEquals(0, raw.length());
  }

  // @Test
  // public void operatorsAndNumbers() {
  //   StringBuilder raw = new StringBuilder("4.1-1.2");   // <-- this will be interesting
  //
  //   Token token = lexer.tokenizeNext(raw);
  //   assertTrue(token instanceof NumberToken);
  //   assertEquals(4.1, token.asExpression().evaluate().asDouble());
  //
  //   token = lexer.tokenizeNext(raw);
  //   assertTrue(token instanceof MinusToken);
  //
  //   token = lexer.tokenizeNext(raw);
  //   assertTrue(token instanceof NumberToken);
  //   assertEquals(1.2, token.asExpression().evaluate().asDouble());
  // }

}
