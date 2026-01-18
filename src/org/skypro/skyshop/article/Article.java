package org.skypro.skyshop.content;

import org.skypro.skyshop.search.Searchable;

/**
 * Неизменяемый класс статьи о товаре.
 */
public final class Article implements Searchable {
    private final String title;
    private final String text;

    public Article(String title, String text) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Название статьи не может быть пустым");
        }
        if (text == null) {
            throw new IllegalArgumentException("Текст статьи не может быть null");
        }
        this.title = title.trim();
        this.text = text;
    }

    @Override
    public String getName() {
        return title;
    }

    @Override
    public String getSearchTerm() {
        return title + " " + text; // Поиск по заголовку + тексту
    }

    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public String toString() {
        return title + "\n" + text;
    }

    @Override
    public String getStringRepresentation() {
        return getName() + " — " + getContentType();
    }
}
