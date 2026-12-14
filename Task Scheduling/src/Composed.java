import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Composed implements Task {
    protected List<Task> subtasks = new ArrayList<>();

    public void addSubtask(Task subtask){
        subtasks.add(subtask);
    }

    public BigDecimal costInEuros() {
        BigDecimal total = BigDecimal.ZERO;
        for (Task subtask : subtasks) {
            total = total.add(subtask.costInEuros());
        }
        return total;
    }
}
