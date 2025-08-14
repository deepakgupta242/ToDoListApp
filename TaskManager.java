import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<String> tasks;

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(String task) {
        if (task != null && !task.trim().isEmpty()) {
            tasks.add(task);
        }
    }

    public void deleteTask(int selectedIndex) {
        tasks.remove(selectedIndex);
    }

    public List<String> getTasks() {
        return new ArrayList<>(tasks);
    }
}