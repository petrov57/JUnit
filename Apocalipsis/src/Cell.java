public class Cell {
    private static final int RECOVERP = 5;

    public enum State {
        SUSCEPTIBLE,
        INFECTED,
        RECOVERED
    }

    private State state;
    private final RandomDecisions randomDecisions;
    private int daysInfected;

    public Cell (){
        this(new RandomDecisionsImpl());
    }

    public Cell(RandomDecisions randomDecisions) {
        this.randomDecisions = randomDecisions;
        this.state = State.SUSCEPTIBLE;
        this.daysInfected = 0;
    }

    State getState () {
        return this.state;
    }

    public void step (boolean hasInfectedNeighbors) {
        if (this.state == State.SUSCEPTIBLE) {
            if (randomDecisions.shouldInfect() || hasInfectedNeighbors) {
                this.state = State.INFECTED;
                this.daysInfected = 0;
            }
        } else if (this.state == State.INFECTED) {
            this.daysInfected++;
            if (this.daysInfected >= RECOVERP) {
                this.state = State.RECOVERED;
            }
        }  //Recovered cells remain recovered
    }
}