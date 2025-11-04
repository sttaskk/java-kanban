package managers;

import tasks.Epic;
import tasks.Subtask;
import tasks.Task;
import tasks.Status;

import java.util.*;

public class InMemoryTaskManager implements TaskManager {
    private final Map<Integer, Task> tasks = new HashMap<>();
    private final Map<Integer, Epic> epics = new HashMap<>();
    private final Map<Integer, Subtask> subtasks = new HashMap<>();
    private int nextTaskId = 1;
    private int nextEpicId = 1;
    private int nextSubtaskId = 1;

    // Хранение истории просмотров
    private final List<Task> history = new LinkedList<>();

    // Статический метод для создания экземпляра менеджера
    public static InMemoryTaskManager getDefault() {
        return new InMemoryTaskManager();
    }

    @Override
    public void addTask(Task task) {
        task.setId(nextTaskId++);
        tasks.put(task.getId(), task);
    }

    @Override
    public void addEpic(Epic epic) {
        epic.setId(nextEpicId++);
        epics.put(epic.getId(), epic);
    }

    @Override
    public void addSubtask(Subtask subtask) {
        if (subtask != null && epics.containsKey(subtask.getEpic().getId())) {
            subtask.setId(nextSubtaskId++);
            subtasks.put(subtask.getId(), subtask);
            subtask.getEpic().addSubtask(subtask);
        } else {
            throw new IllegalArgumentException("Эпик не существует или подзадача невалидна");
        }
    }

    @Override
    public Task getTask(int id) {
        Task task = tasks.get(id);
        if (task != null) {
            addToHistory(task);
        }
        return task;
    }

    @Override
    public Epic getEpic(int id) {
        Epic epic = epics.get(id);
        if (epic != null) {
            addToHistory(epic);
        }
        return epic;
    }

    @Override
    public Subtask getSubtask(int id) {
        Subtask subtask = subtasks.get(id);
        if (subtask != null) {
            addToHistory(subtask);
        }
        return subtask;
    }

    private void addToHistory(Task task) {
        if (history.size() == 10) {
            history.remove(0);
        }
        history.add(task);
    }

    @Override
    public List<Task> getHistory() {
        return new ArrayList<>(history);
    }

    @Override
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public List<Epic> getAllEpics() {
        return new ArrayList<>(epics.values());
    }

    @Override
    public List<Subtask> getAllSubtasks() {
        return new ArrayList<>(subtasks.values());
    }

    @Override
    public void deleteTask(int id) {
        tasks.remove(id);
    }

    @Override
    public void deleteSubtask(int id) {
        Subtask subtask = subtasks.remove(id);
        if (subtask != null) {
            subtask.getEpic().removeSubtask(subtask);
            updateEpicStatus(subtask.getEpic());
        }
    }

    @Override
    public void deleteEpic(int id) {
        Epic epic = epics.remove(id);
        if (epic != null) {
            for (Subtask subtask : new ArrayList<>(epic.getSubtasks())) {
                subtasks.remove(subtask.getId());
            }
        }
    }

    @Override
    public void deleteAllTasks() {
        tasks.clear();
    }

    @Override
    public void deleteAllSubtasks() {
        subtasks.clear();
        for (Epic epic : epics.values()) {
            epic.getSubtasks().clear();
            updateEpicStatus(epic);
        }
    }

    @Override
    public void deleteAllEpics() {
        epics.clear();
        subtasks.clear();
    }

    private void updateEpicStatus(Epic epic) {
        boolean hasTaskDue = false;
        boolean hasTasksDone = true;
        for (Subtask subtask : epic.getSubtasks()) {
            if (subtask.getStatus() == Status.IN_PROGRESS) {
                hasTaskDue = true;
            }
            if (subtask.getStatus() != Status.DONE) {
                hasTasksDone = false;
            }
        }
        if (epic.getSubtasks().isEmpty()) {
            epic.setStatus(Status.NEW);
        } else if (hasTasksDone) {
            epic.setStatus(Status.DONE);
        } else if (hasTaskDue) {
            epic.setStatus(Status.IN_PROGRESS);
        } else {
            epic.setStatus(Status.NEW);
        }
    }

    // Методы обновления задач, подзадач и эпиков
    public void updateTask(Task task) {
        tasks.put(task.getId(), task);
    }

    public void updateSubtask(Subtask subtask) {
        subtasks.put(subtask.getId(), subtask);
        updateEpicStatus(subtask.getEpic()); // Обновление статуса эпика
    }

    public void updateEpic(Epic epic) {
        epics.put(epic.getId(), epic);
    }
}



