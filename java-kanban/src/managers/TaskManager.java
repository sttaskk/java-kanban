package managers;

import tasks.Epic;
import tasks.Subtask;
import tasks.Task;

import java.util.List;

public interface TaskManager {
    void addTask(Task task);
    void addEpic(Epic epic);
    void addSubtask(Subtask subtask);

    Task getTask(int id);
    Epic getEpic(int id);
    Subtask getSubtask(int id);
    List<Task> getHistory(); // Метод для получения истории просмотров

    List<Task> getAllTasks();
    List<Epic> getAllEpics();
    List<Subtask> getAllSubtasks();

    void deleteTask(int id);
    void deleteSubtask(int id);
    void deleteEpic(int id);
    void deleteAllTasks();
    void deleteAllSubtasks();
    void deleteAllEpics();
}