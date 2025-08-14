import javax.swing.SwingUtilities;

// Make sure ToDoListFrame is imported if it's in another package
// import your.package.name.ToDoListFrame;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TaskManager taskManager = new TaskManager();
            ToDoListFrame frame = new ToDoListFrame(taskManager);
            frame.setVisible(true);
        });
    }
}