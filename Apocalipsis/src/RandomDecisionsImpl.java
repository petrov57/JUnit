import java.util.Random;

public class RandomDecisionsImpl implements RandomDecisions{

    private static double PINFECT = 0.00006;
    Random random = new Random();

    @Override
    public boolean shouldInfect() {
        return random.nextDouble() < PINFECT;
    }

}
