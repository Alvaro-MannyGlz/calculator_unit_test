import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculatorTest {


    Calculator calc = new Calculator();

    @Test
    void testAddition() {
        assertEquals(13, calc.add(6, 7));
    }

    @Test
    void testSubtraction() {
        assertEquals(6, calc.subtract(13, 7));
    }

    @Test
    void testMultiplication() {
        assertEquals(50, calc.multiply(5, 10));
    }

    @Test
    void testDivision() {
        assertEquals(2.5, calc.divide(10, 4));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.divide(10,0);
        });
    }    
}
