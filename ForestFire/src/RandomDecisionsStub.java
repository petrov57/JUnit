public class RandomDecisionsStub implements RandomDecisions{

    private boolean grow;
    private boolean burn;

    public void setGrow(boolean grow) {
        this.grow = grow;
    }

    public void setBurn(boolean burn) {
        this.burn = burn;
    }

    @Override
    public boolean shouldGrow() {
        return grow;
    }

    @Override
    public boolean shouldBurn() {
        return burn;
    }
}
