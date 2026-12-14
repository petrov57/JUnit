import java.util.Random;

public class RandomDecisionsImpl implements RandomDecisions {
    private static final double PBURN = 0.00006;
    private static final double PGROWTH = 0.01;

    private final Random random = new Random();

    @Override
    public boolean shouldGrow() {
        return random.nextDouble() < PGROWTH;
    }

    @Override
    public boolean shouldBurn() {
        return random.nextDouble() < PBURN;
    }
}
