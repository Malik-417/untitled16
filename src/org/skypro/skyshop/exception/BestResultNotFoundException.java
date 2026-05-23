package org.skypro.skyshop.exception;

/**
 * Проверяемое исключение, которое выбрасывается, когда не найден
 * наиболее подходящий результат поиска.
 */
public class BestResultNotFoundException extends Exception {
    
    public BestResultNotFoundException(String searchQuery) {
        super("Не найдено подходящего результата для поискового запроса: '" + searchQuery + "'");
    }
    
    public BestResultNotFoundException(String searchQuery, Throwable cause) {
        super("Не найдено подходящего результата для поискового запроса: '" + searchQuery + "'", cause);
    }
}
