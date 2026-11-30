import java.math.BigDecimal;

public abstract class Composed implements Task {

    public void addSubtask(Task subtask){}

    public BigDecimal costInEuros() {
        return BigDecimal.ZERO;
    }
}