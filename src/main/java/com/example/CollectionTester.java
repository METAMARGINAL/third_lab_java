package org.example;

import java.util.List;

/**
 * Класс для тестирования производительности основных операций списков (List).
 */
public class CollectionTester {

    private final int executions;

    /**
     * Конструктор инициализирует количество операций для тестов.
     *
     * @param executions количество повторений каждой операции (например, 50000)
     */
    public CollectionTester(int executions) {
        this.executions = executions;
    }

    /**
     * Запускает полный цикл тестов для переданного списка.
     * Важно: порядок вызовов имеет значение, так как тесты мутируют коллекцию.
     *
     * @param list тестируемая коллекция
     * @return массив результатов {@link TestResult}
     */
    public TestResult[] runTests(List<Integer> list) {
        String name = list.getClass().getSimpleName();

        TestResult addResult = testAdd(list, name);           // Наполняем список (в конец)
        TestResult insertResult = testInsert(list, name);     // Вставляем элементы в середину
        TestResult getResult = testGet(list, name);           // Читаем элементы по индексу
        TestResult searchResult = testSearch(list, name);     // Ищем значения
        TestResult deleteResult = testDelete(list, name);     // Удаляем элементы (с начала)

        return new TestResult[]{addResult, insertResult, getResult, searchResult, deleteResult};
    }

    private TestResult testAdd(List<Integer> list, String listName) {
        long startTime = System.nanoTime();
        for (int i = 0; i < executions; i++) {
            list.add(i);
        }
        long endTime = System.nanoTime();
        return createResult(listName, "add (end)", endTime - startTime);
    }

    private TestResult testInsert(List<Integer> list, String listName) {
        long startTime = System.nanoTime();
        for (int i = 0; i < executions; i++) {
            // Вставка ровно в середину списка
            list.add(list.size() / 2, i);
        }
        long endTime = System.nanoTime();
        return createResult(listName, "insert (mid)", endTime - startTime);
    }

    private TestResult testGet(List<Integer> list, String listName) {
        long startTime = System.nanoTime();
        for (int i = 0; i < executions; i++) {
            list.get(executions / 2);
        }
        long endTime = System.nanoTime();
        return createResult(listName, "get (index)", endTime - startTime);
    }

    private TestResult testSearch(List<Integer> list, String listName) {
        long startTime = System.nanoTime();
        for (int i = 0; i < executions; i++) {
            // Ищем элемент, которого точно нет (-1), чтобы заставить коллекцию
            // пройтись по всем элементам (худший сценарий O(N))
            // Для ускорения тестов количество поисков уменьшено, иначе ждать придется долго
            list.contains(-1);
        }
        long endTime = System.nanoTime();
        return createResult(listName, "search (value)", endTime - startTime);
    }

    private TestResult testDelete(List<Integer> list, String listName) {
        long startTime = System.nanoTime();
        // Удаляем ровно то количество, которое добавили в testAdd
        for (int i = 0; i < executions; i++) {
            list.remove(0);
        }
        long endTime = System.nanoTime();
        return createResult(listName, "delete (start)", endTime - startTime);
    }

    private TestResult createResult(String listName, String method, long timeNanos) {
        double timeMs = timeNanos / 1_000_000.0;
        return new TestResult(listName, method, executions, timeMs);
    }
}