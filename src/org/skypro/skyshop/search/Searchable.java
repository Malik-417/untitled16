package org.skypro.skyshop.search;

/**
 * Интерфейс для объектов, поддерживающих поиск.
 */
public interface Searchable {
    String getName();
    String getSearchTerm();
    String getContentType();

    /**
     * Преобразует объект в строку вида "имя — тип".
     */
    default String getStringRepresentation() {
        return getName() + " — " + getContentType();
    }
}
