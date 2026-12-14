
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RecoveredTest {

    private Cell cell;
    private RandomDecisionsStub stub;

    @BeforeEach
    public void setUp() {
        stub = new RandomDecisionsStub();
        cell = new Cell(stub);

        stub.setInfect(true);
        cell.step(false);

        for (int i = 0; i < 5; i++) {
            cell.step(false);
        }

        stub.setInfect(false);
    }

    @Test
    public void testInitialState() {
        assertEquals(Cell.State.RECOVERED, cell.getState());
    }

    @Test
    public void testRecoveredRemainsRecovered() {
        cell.step(false);

        assertEquals(Cell.State.RECOVERED, cell.getState());
    }

    @Test
    public void testRecoveredDoesNotGetInfectedWithNeighbors() {
        cell.step(true);

        assertEquals(Cell.State.RECOVERED, cell.getState());
    }

    @Test
    public void testRecoveredDoesNotGetSpontaneouslyInfected() {
        stub.setInfect(true);
        cell.step(false);

        assertEquals(Cell.State.RECOVERED, cell.getState());
    }

    @Test
    public void testRecoveredDoesNotGetInfectedWithBothConditions() {
        stub.setInfect(true);
        cell.step(true);

        assertEquals(Cell.State.RECOVERED, cell.getState());
    }
}
