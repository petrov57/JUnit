import java.util.Random;

public class RandomDecisionsStub implements RandomDecisions {

    private boolean infect;

    @Override
    public boolean shouldInfect() {
        return infect;
    }

    public void setInfect(boolean infect) {
        this.infect = infect;
    }

}
