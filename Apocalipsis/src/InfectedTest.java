
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InfectedTest {

    private Cell cell;
    private RandomDecisionsStub stub;

    @BeforeEach
    public void setUp() {
        stub = new RandomDecisionsStub();
        cell = new Cell(stub);

        stub.setInfect(true);
        cell.step(false);
        stub.setInfect(false);
    }

    @Test
    public void testInitialState() {
        assertEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    public void testInfectedAfterOneDayRemainsInfected() {
        cell.step(false);

        assertEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    public void testInfectedAfterOneDayRemainsInfectedWithNeighbors() {
        cell.step(true);

        assertEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    public void testInfectedAfter4DaysRemainsInfected() {
        for (int i = 0; i < 4; i++) {
            cell.step(false);
        }

        assertEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    public void testInfectedAfter4DaysRemainsInfectedWithNeighbors() {
        for (int i = 0; i < 4; i++) {
            cell.step(true);
        }

        assertEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    public void testInfectedAfter5DaysRecovers() {
        for (int i = 0; i < 5; i++) {
            cell.step(false);
        }

        assertEquals(Cell.State.RECOVERED, cell.getState());
    }

    @Test
    public void testInfectedAfter5DaysRecoversWithNeighbors() {
        for (int i = 0; i < 5; i++) {
            cell.step(true);
        }

        assertEquals(Cell.State.RECOVERED, cell.getState());
    }
}
