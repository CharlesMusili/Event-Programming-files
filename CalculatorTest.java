import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.event.ActionEvent;

public class CalculatorTest {

    @Test
    void testAdditionButtonUpdatesResult() {
        Calculator calc = new Calculator();

        // Simulate user input
        calc.getInput1().setText("5");
        calc.getInput2().setText("3");

        // Fire button click programmatically
        calc.getAddButton().doClick();

        // Assert result
        assertEquals("8", calc.getResultLabel().getText());
    }
}