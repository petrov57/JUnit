import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CellEmptyTest {
    private Cell cell;
    private RandomDecisionsStub stub;

    @BeforeEach
    public void setUp(){
        stub = new RandomDecisionsStub();
        cell = new Cell(stub);
    }

    @Test
    public void testInitialState(){
        assertEquals(Cell.State.EMPTY, cell.getState());
    }

    @Test
    public void testGrowOnEmptyCell() {
        stub.setGrow(true);
        cell.step(false);
        assertEquals(Cell.State.TREE, cell.getState());
    }

    @Test
    public void testEmptyRemainsEmpty(){
        stub.setGrow(false);
        cell.step(false);
        assertEquals(Cell.State.EMPTY, cell.getState());
    }

    @Test
    public void testGrowOnEmptyCellWithBurningNeighbors(){
        stub.setGrow(true);
        cell.step(true);
        assertEquals(Cell.State.TREE, cell.getState());
    }

    @Test
    public void testEmptyWithBurningNeighbors (){
        stub.setGrow(false);
        cell.step(true);
        assertEquals(Cell.State.EMPTY, cell.getState());
    }

}
