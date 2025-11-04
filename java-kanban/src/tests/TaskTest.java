package tests;

import org.junit.jupiter.api.Test;
import tasks.Task;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TaskTest {

    @Test
    public void testTaskEqualityById() {
        Task task1 = new Task("Задача 1", "Описание задачи 1");
        Task task2 = new Task("Задача 2", "Описание задачи 2");
        assertEquals(task1, task1);
        assertEquals(task1, new Task("Задача 1", "Описание задачи 1")); // Проверка на равенство по ID
    }
}