package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

class CollectionTesterTest {

    private CollectionTester tester;
    // Используем небольшое число для тестов, чтобы сборка проходила мгновенно
    private final int executions = 100;

    @BeforeEach
    void setUp() {
        tester = new CollectionTester(executions);
    }

    @Test
    @DisplayName("Проверка возврата правильного количества результатов")
    void testRunTestsReturnsCorrectAmountOfResults() {
        TestResult[] results = tester.runTests(new ArrayList<>());
        // Теперь мы ожидаем 5 результатов: add, insert, get, search, delete
        assertEquals(5, results.length, "Должно быть ровно 5 результатов тестирования");
    }

    @Test
    @DisplayName("Проверка наличия новых методов (search и insert) в результатах")
    void testNewMethodsArePresent() {
        TestResult[] results = tester.runTests(new ArrayList<>());

        assertEquals("insert (mid)", results[1].methodName());
        assertEquals("search (value)", results[3].methodName());
    }

    @Test
    @DisplayName("Проверка корректности данных для ArrayList")
    void testRunTestsContentForArrayList() {
        TestResult[] results = tester.runTests(new ArrayList<>());

        assertEquals("ArrayList", results[0].collectionName());
        assertEquals("add (end)", results[0].methodName());
        assertEquals(executions, results[0].executions());
        assertTrue(results[0].timeMs() >= 0, "Время выполнения не может быть отрицательным");
    }
}