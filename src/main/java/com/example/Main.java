package org.example;

import java.util.ArrayList;
import java.util.LinkedList;

/**
 * Главный класс приложения. Запускает тесты и выводит результаты в консоль.
 */
public class Main {
    public static void main(String[] args) {
        // Используем 50_000 операций. 1000 слишком мало для современных процессоров,
        // время выполнения будет стремиться к 0 миллисекунд.
        int iterations = 50000;

        CollectionTester tester = new CollectionTester(iterations);

        TestResult[] arrayListResults = tester.runTests(new ArrayList<>());
        TestResult[] linkedListResults = tester.runTests(new LinkedList<>());

        printTable(arrayListResults, linkedListResults);
    }

    /**
     * Выводит результаты тестирования в виде отформатированной таблицы.
     *
     * @param results Массивы результатов (varargs)
     */
    private static void printTable(TestResult[]... results) {
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("| %-15s | %-10s | %-15s | %-15s |%n", "Коллекция", "Метод", "Кол-во вызовов", "Время (мс)");
        System.out.println("-------------------------------------------------------------------------");

        for (TestResult[] resultGroup : results) {
            for (TestResult res : resultGroup) {
                System.out.printf("| %-15s | %-10s | %-15d | %-15.4f |%n",
                        res.collectionName(),
                        res.methodName(),
                        res.executions(),
                        res.timeMs());
            }
            System.out.println("-------------------------------------------------------------------------");
        }
    }
}