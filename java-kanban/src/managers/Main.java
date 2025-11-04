package managers;

import tasks.Epic;
import tasks.Subtask;
import tasks.Task;
import tasks.Status;

public class Main {

    public static void main(String[] args) {
        // Создание объекта manager через метод getDefault()
        InMemoryTaskManager manager = InMemoryTaskManager.getDefault();

        // Создание задач и эпиков
        Task task1 = new Task("Переезд", "Сбор коробок");
        Task task2 = new Task("Упаковка кошки", "Упаковать кошку в коробку");
        Epic epic1 = new Epic("Важный эпик 1", "Масштабный проект");

        manager.addEpic(epic1);

        Subtask subtask1 = new Subtask("Задача 1", "Подзадача 1", epic1);
        Subtask subtask2 = new Subtask("Задача 2", "Подзадача 2", epic1);

        // Добавление задач и подзадач в менеджер
        manager.addTask(task1);
        manager.addTask(task2);
        manager.addSubtask(subtask1);
        manager.addSubtask(subtask2);

        // Вывод всех задач, эпиков и подзадач
        printAllTasks(manager);

        // Вывод задачи и её статуса по ID
        System.out.println("Задача с id 1: " + manager.getTask(1));

        // Изменение статусов и проверка
        task1.setStatus(Status.IN_PROGRESS);
        subtask1.setStatus(Status.DONE);

        manager.updateTask(task1);
        manager.updateSubtask(subtask1);
        manager.updateEpic(epic1);

        System.out.println("Задача 1 статус: " + manager.getTask(task1.getId()).getStatus());
        System.out.println("Эпик 1 статус: " + manager.getEpic(epic1.getId()).getStatus());

        // Вызов удаления
        manager.deleteTask(task1.getId());
        System.out.println("Задачи после удаления задачи 1: " + manager.getAllTasks());

        manager.deleteSubtask(subtask1.getId());
        System.out.println("Подзадачи после удаления подзадачи 1: " + manager.getAllSubtasks());

        manager.deleteEpic(epic1.getId());
        System.out.println("Эпики после удаления эпика 1: " + manager.getAllEpics());

        // Удаление всех задач, подзадач и эпиков
        manager.deleteAllTasks();
        manager.deleteAllSubtasks();
        manager.deleteAllEpics();

        System.out.println("Задачи после удаления всех: " + manager.getAllTasks());
        System.out.println("Подзадачи после удаления всех: " + manager.getAllSubtasks());
        System.out.println("Эпики после удаления всех: " + manager.getAllEpics());
    }

    private static void printAllTasks(TaskManager manager) {
        System.out.println("Задачи:");
        for (Task task : manager.getAllTasks()) {
            System.out.println(task);
        }
        System.out.println("Эпики:");
        for (Epic epic : manager.getAllEpics()) {
            System.out.println(epic);
            for (Subtask subtask : epic.getSubtasks()) {
                System.out.println("--> " + subtask);
            }
        }
        System.out.println("Подзадачи:");
        for (Subtask subtask : manager.getAllSubtasks()) {
            System.out.println(subtask);
        }

        System.out.println("История:");
        for (Task task : manager.getHistory()) {
            System.out.println(task);
        }
    }
}