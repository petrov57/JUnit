import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CellBurningTest {
    private Cell cell;
    private RandomDecisionsStub stub;

    @BeforeEach
    public void setUp() {
        stub = new RandomDecisionsStub();
        cell = new Cell(stub);

        // EMPTY -> TREE
        stub.setGrow(true);
        cell.step(false);

        // TREE -> BURNING
        cell.step(true);
    }

    @Test
    public void testInitialState() {
        assertEquals(Cell.State.BURNING, cell.getState());
    }

    @Test
    public void testBurningToEmpty() {
        cell.step(false);
        assertEquals(Cell.State.EMPTY, cell.getState());
    }

    @Test
    public void testBurningToEmptyWithNeighbors() {
        cell.step(true);
        assertEquals(Cell.State.EMPTY, cell.getState());
    }

    //Assegurar-nos de què no passa directament de BURNING --> TREE
    @Test
    public void testBurningDoesNotGrowImmediately() {
        stub.setGrow(true);
        cell.step(false);
        assertEquals(Cell.State.EMPTY, cell.getState());
    }



}
