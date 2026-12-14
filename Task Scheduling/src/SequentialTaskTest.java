
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SequentialTaskTest {

    private Sequential task;

    @BeforeEach
    public void setUp() {
        task = new Sequential();
    }

    @Test
    public void testEmptySequentialCost() {
        assertEquals(0, BigDecimal.ZERO.compareTo(task.costInEuros()));
    }

    @Test
    public void testEmptySequentialDuration() {
        assertEquals(0, task.durationInDays());
    }

    @Test
    public void testAddOneSubtask() {
        task.addSubtask(new Simple(new BigDecimal("100"), 5));

        assertEquals(0, task.costInEuros().compareTo(new BigDecimal("100")));
        assertEquals(5, task.durationInDays());
    }

    @Test
    public void testAddMultipleSubtasks() {
        task.addSubtask(new Simple(new BigDecimal("100"), 5));
        task.addSubtask(new Simple(new BigDecimal("200"), 10));
        task.addSubtask(new Simple(new BigDecimal("300"), 20));

        assertEquals(0, task.costInEuros().compareTo(new BigDecimal("600")));
        assertEquals(35, task.durationInDays());
    }

    @Test
    public void testDecimalCostSubtasks() {
        task.addSubtask(new Simple(new BigDecimal("100.50"), 5));
        task.addSubtask(new Simple(new BigDecimal("200.75"), 10));
        task.addSubtask(new Simple(new BigDecimal("300.25"), 20));

        assertEquals(0, task.costInEuros().compareTo(new BigDecimal("601.50")));
        assertEquals(35, task.durationInDays());
    }

    @Test
    public void testAddSequentialSubtask() {
        Sequential subtask = new Sequential();

        subtask.addSubtask(new Simple(new BigDecimal("100"), 5));
        subtask.addSubtask(new Simple(new BigDecimal("200"), 10));

        task.addSubtask(subtask);
        task.addSubtask(new Simple(new BigDecimal("300"), 15));

        assertEquals(0, task.costInEuros().compareTo(new BigDecimal("600")));
        assertEquals(30, task.durationInDays());
    }

    @Test
    public void testZeroCostSubtask() {
        task.addSubtask(new Simple(BigDecimal.ZERO, 5));

        assertEquals(0, task.costInEuros().compareTo(BigDecimal.ZERO));
        assertEquals(5, task.durationInDays());
    }

    @Test
    public void testZeroDurationSubtask() {
        task.addSubtask(new Simple(new BigDecimal("100"), 0));

        assertEquals(0, task.costInEuros().compareTo(new BigDecimal("100")));
        assertEquals(0, task.durationInDays());
    }

    @Test
    public void testAddParallelSubtask() {
        Parallel subtask = new Parallel();

        subtask.addSubtask(new Simple(new BigDecimal("100"), 5));
        subtask.addSubtask(new Simple(new BigDecimal("200"), 10));

        task.addSubtask(subtask);
        task.addSubtask(new Simple(new BigDecimal("300"), 15));

        assertEquals(0, task.costInEuros().compareTo(new BigDecimal("600")));
        assertEquals(25, task.durationInDays());
    }
}
