package tasks;

import java.util.ArrayList;
import java.util.List;

public class Epic extends Task {
    private final List<Subtask> subtasks;

    public Epic(String title, String description) {
        super(title, description);
        this.subtasks = new ArrayList<>();
    }

    public List<Subtask> getSubtasks() {
        return subtasks;
    }

    public void addSubtask(Subtask subtask) {
        // Добавление подзадачи в список
        if (subtask != null) {
            subtasks.add(subtask);
        }
    }

    public void removeSubtask(Subtask subtask) {
        subtasks.remove(subtask);
    }
}