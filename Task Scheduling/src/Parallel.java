public class Parallel extends Composed implements Task{
    @Override
    public int durationInDays() {
        int maxDuration = 0;
        for (Task subtask : subtasks) {
            int duration = subtask.durationInDays();
            if (duration > maxDuration) {
                maxDuration = duration;
            }
        }
        return maxDuration;
    }
}

