import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Addition;
import spreadsheet.Model.Expression.Division;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Subtraction;
import spreadsheet.Model.Expression.Terminal;

import static org.junit.jupiter.api.Assertions.*;

public class Milestone1_sampleTests {
  private CellRepository repository;

  @BeforeEach
  void setup() {

  }

  // Milestone 1 sample tests

  @Test
  public void terminalNodeTest() {
    Terminal t = new Terminal(new CellValue(2.5));
    Double val = t.evaluate().asDouble();
    assertNotNull(val);
    assertEquals(2.5, val.doubleValue());
  }

  @Test
  public void additionNodeTest() {
    Terminal t1 = new Terminal(new CellValue(2.5));
    Terminal t2 = new Terminal(new CellValue(5.5));
    Addition a = new Addition(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(8, result.doubleValue());
  }

  @Test
  public void subtractionNodeTest() {
    Terminal t1 = new Terminal(new CellValue(2.5));
    Terminal t2 = new Terminal(new CellValue(5.5));
    Subtraction a = new Subtraction(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(-3, result.doubleValue());
  }

  @Test
  public void multiplicationNodeTest() {
    Terminal t1 = new Terminal(new CellValue(2));
    Terminal t2 = new Terminal(new CellValue(5));
    Multiplication a = new Multiplication(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(10, result.doubleValue());
  }

  @Test
  public void divisionNodeTest() {
    Terminal t1 = new Terminal(new CellValue(6));
    Terminal t2 = new Terminal(new CellValue(2));
    Division a = new Division(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(3, result.doubleValue());
  }
}
