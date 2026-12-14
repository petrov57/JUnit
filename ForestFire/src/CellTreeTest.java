import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CellTreeTest {
    private Cell cell;
    private RandomDecisionsStub stub;

    @BeforeEach
    public void setUp() {
        stub = new RandomDecisionsStub();
        cell = new Cell(stub);

        stub.setGrow(true);
        cell.step(false);
    }

    @Test
    public void testInitialState() {
        assertEquals(Cell.State.TREE, cell.getState());
    }

    @Test
    public void testBurnOnTreeCell(){
        stub.setBurn(true);
        cell.step(false);
        assertEquals(Cell.State.BURNING, cell.getState());
    }

    @Test
    public void testBurnOnTreeCellWithNeighbors(){
        stub.setBurn(false);
        cell.step(true);
        assertEquals(Cell.State.BURNING, cell.getState());
    }

    @Test
    public void testTreeRemainsTree() {
        stub.setBurn(false);

        cell.step(false);

        assertEquals(Cell.State.TREE, cell.getState());
    }
}