package tests;
import managers.*;
import tasks.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TaskManagerTest {
    private TaskManager taskManager;
    private Epic epic1;
    private Subtask subtask1;
    private Subtask subtask2;

    @BeforeEach
    public void setUp() {
        taskManager = Managers.getDefault();
        epic1 = new Epic("Важный эпик 1", "Описание эпика");
        subtask1 = new Subtask("Подзадача 1", "Описание подзадачи 1", epic1);
        subtask2 = new Subtask("Подзадача 2", "Описание подзадачи 2", epic1);
        taskManager.addEpic(epic1);
        taskManager.addSubtask(subtask1);
        taskManager.addSubtask(subtask2);
    }

    @Test
    public void testInMemoryTaskManagerCanAddAndRetrieveTasks() {
        Task task3 = new Task("Задача 3", "Описание задачи 3");
        taskManager.addTask(task3);
        assertEquals(task3, taskManager.getTask(task3.getId()));
    }

    @Test
    public void testTaskIdsDoNotConflict() {
        Task task1 = new Task("Задача 1", "Описание задачи 1");
        Task task2 = new Task("Задача 2", "Описание задачи 2");
        taskManager.addTask(task1);
        taskManager.addTask(task2);

        assertEquals(task1, taskManager.getTask(task1.getId()));
        assertEquals(task2, taskManager.getTask(task2.getId()));
    }

    @Test
    public void testTaskImmutabilityAfterAddition() {
        Task originalTask = new Task("Неизменная задача", "Описание");
        taskManager.addTask(originalTask);
        int originalId = originalTask.getId();

        assertEquals("Неизменная задача", taskManager.getTask(originalId).getTitle());
        assertEquals("Описание", taskManager.getTask(originalId).getDescription());
    }

    @Test
    public void testManagersUtilityClassReturnsInitializedManager() {
        assertNotNull(Managers.getDefault());
        assertNotNull(Managers.getDefaultHistory());
    }

    @Test
    public void testTaskHistoryMaintainsPreviousState() {
        Task task3 = new Task("Задача 3", "Описание задачи 3");
        taskManager.addTask(task3);

        // Изменяем статус
        task3.setStatus(Status.IN_PROGRESS);
        taskManager.getTask(task3.getId());

        List<Task> history = taskManager.getHistory();
        assertEquals(1, history.size());
        assertEquals(task3, history.get(0));
    }
}