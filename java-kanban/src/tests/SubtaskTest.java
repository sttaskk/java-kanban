package tests;
import org.junit.jupiter.api.Test;
import tasks.Epic;
import tasks.Subtask;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubtaskTest {

    @Test
    public void testSubtaskEqualityById() {
        Epic epic1 = new Epic("Важный эпик 1", "Описание эпика");
        Subtask subtask1 = new Subtask("Подзадача 1", "Описание подзадачи 1", epic1);
        Subtask subtask2 = new Subtask("Подзадача 2", "Описание подзадачи 2", epic1);

        assertEquals(subtask1, subtask1); // Проверка равенства самого себя
        assertEquals(subtask1, new Subtask("Подзадача 1", "Описание подзадачи 1", epic1)); // Проверка равенства по ID
    }
}
