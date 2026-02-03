import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.CellValue;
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
}
