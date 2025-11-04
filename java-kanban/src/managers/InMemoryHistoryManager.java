package managers;

import tasks.Task;

import java.util.LinkedList;
import java.util.List;

public class InMemoryHistoryManager implements HistoryManager {

    private final List<Task> history = new LinkedList<>();
    private static final int MAX_HISTORY_SIZE = 10; // Константа для максимального размера истории

    @Override
    public void add(Task task) {
        // Проверка на null
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        // Если история полная, удаляем самый старый элемент
        if (history.size() == MAX_HISTORY_SIZE) {
            history.remove(0);
        }

        // Добавление новой задачи в историю
        history.add(task);
    }

    @Override
    public List<Task> getHistory() {
        // Возврат в новую коллекцию
        return new LinkedList<>(history);
    }
}