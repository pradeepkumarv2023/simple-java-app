import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void testPeakAndHighDemand() {
        double result = App.calculateFare(10, true, 60);
        assertEquals(200.0, result);
    }

    @Test
    void testNonPeakLowDemand() {
        double result = App.calculateFare(10, false, 10);
        assertEquals(100.0, result);
    }

    @Test
    void testOnlyPeak() {
        double result = App.calculateFare(10, true, 10);
        assertEquals(150.0, result);
    }
}