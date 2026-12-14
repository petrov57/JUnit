public class Cell {

    public enum State {
        EMPTY,
        TREE,
        BURNING
    }

    private State state;
    private final RandomDecisions randomDecisions;


    public Cell (){
        this(new RandomDecisionsImpl());
    }

    public Cell(RandomDecisions randomDecisions) {
        this.randomDecisions = randomDecisions;
        this.state = State.EMPTY;
    }

    State getState () {
        return this.state;
    }

    public void step (boolean hasBurningNeighbors) {
        if (this.state == State.EMPTY) {
            if (randomDecisions.shouldGrow()) {
                this.state = State.TREE;
            }
        } else if (this.state == State.TREE) {
            if (hasBurningNeighbors || randomDecisions.shouldBurn()) {
                this.state = State.BURNING;
            }
        } else if (this.state == State.BURNING) {
            this.state = State.EMPTY;
        }
    }
}