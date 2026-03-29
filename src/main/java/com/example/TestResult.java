package org.example;

/**
 * Record (класс данных) для хранения результатов тестирования производительности.
 *
 * @param collectionName Название тестируемой коллекции (например, ArrayList)
 * @param methodName     Название тестируемого метода (add, get, delete)
 * @param executions     Количество выполнений операции
 * @param timeMs         Затраченное время в миллисекундах
 */
public record TestResult(String collectionName, String methodName, int executions, double timeMs) {
}