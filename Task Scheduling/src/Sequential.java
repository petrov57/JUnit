public class Sequential extends Composed implements Task{

    @Override
    public int durationInDays() {
        int totalDuration = 0;
        for (Task subtask : subtasks) {
            totalDuration += subtask.durationInDays();
        }
        return totalDuration;
    }
}
