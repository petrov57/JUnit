import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SusceptibleTest {

    private Cell cell;
    private RandomDecisionsStub stub;

    @BeforeEach
    public void setUp() {
        stub = new RandomDecisionsStub();
        cell = new Cell(stub);
    }

    @Test
    public void testInitialState(){
        assertEquals(Cell.State.SUSCEPTIBLE, cell.getState());
    }

    @Test
    public void testSpontaneousInfection(){
        stub.setInfect(true);
        cell.step(false);

        assertEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    public void testSpontaneousInfectionWithNeighbors() {
        stub.setInfect(true);
        cell.step(true);

        assertEquals(Cell.State.INFECTED, cell.getState());
    }


    @Test
    public void testInfectionWithNeighbors(){
        stub.setInfect(false);
        cell.step(true);

        assertEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    public void testSusceptibleRemainsSusceptible(){
        stub.setInfect(false);
        cell.step(false);

        assertEquals(Cell.State.SUSCEPTIBLE, cell.getState());
    }
}
