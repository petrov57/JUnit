
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleTaskTest {

    private Simple task;

    @BeforeEach
    public void setUp() {
        task = new Simple(new BigDecimal("100"), 5);
    }

    @Test
    public void testCostInEuros() {
        assertEquals(0, new BigDecimal("100").compareTo(task.costInEuros()));
    }

    @Test
    public void testDurationInDays() {
        assertEquals(5, task.durationInDays());
    }

    @Test
    public void testCostInEurosDecimal() {
        task = new Simple(new BigDecimal("100.75"), 5);

        assertEquals(0, new BigDecimal("100.75").compareTo(task.costInEuros()));
    }

    @Test
    public void testCostInEurosEqualsZero() {
        task = new Simple(BigDecimal.ZERO, 5);

        assertEquals(0, BigDecimal.ZERO.compareTo(task.costInEuros()));
    }

    @Test
    public void testDurationInDaysEqualsZero() {
        task = new Simple(new BigDecimal("100"), 0);

        assertEquals(0, task.durationInDays());
    }
}
