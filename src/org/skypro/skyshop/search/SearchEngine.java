package org.skypro.skyshop.search;

import org.skypro.skyshop.exception.BestResultNotFoundException;

/**
 * Движок для поиска по объектам типа Searchable.
 */
public class SearchEngine {
    private final Searchable[] searchableItems;
    private int size;

    public SearchEngine(int capacity) {
        this.searchableItems = new Searchable[capacity];
        this.size = 0;
    }

    public void add(Searchable item) {
        if (item == null) {
            throw new IllegalArgumentException("Нельзя добавить null");
        }
        if (size >= searchableItems.length) {
            System.out.println("Массив переполнен, не могу добавить: " + item.getName());
            return;
        }
        searchableItems[size] = item;
        size++;
    }

    public Searchable[] search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new Searchable[5];
        }

        Searchable[] results = new Searchable[5];
        int count = 0;

        for (int i = 0; i < size; i++) {
            Searchable item = searchableItems[i];
            if (item.getSearchTerm().toLowerCase()
                    .contains(query.toLowerCase())) {
                results[count] = item;
                count++;
                if (count == 5) break;
            }
        }

        return results;
    }

    public Searchable findBestMatch(String search) throws BestResultNotFoundException {
        if (search == null || search.trim().isEmpty()) {
            throw new BestResultNotFoundException(search);
        }

        Searchable bestMatch = null;
        int maxCount = 0;

        for (int i = 0; i < size; i++) {
            Searchable item = searchableItems[i];
            String searchTerm = item.getSearchTerm();

            int count = countOccurrences(searchTerm.toLowerCase(), search.toLowerCase());

            if (count > maxCount) {
                maxCount = count;
                bestMatch = item;
            }
        }

        if (bestMatch == null) {
            throw new BestResultNotFoundException(search);
        }
        
        return bestMatch;
    }

    // Вспомогательный метод для подсчёта количества вхождений подстроки
    private int countOccurrences(String text, String substring) {
        if (text == null || substring == null || substring.isEmpty()) {
            return 0;
        }

        int count = 0;
        int index = 0;
        int subLen = substring.length();

        while (true) {
            index = text.indexOf(substring, index);
            if (index == -1) {
                break;
            }
            count++;
            index += subLen; // сдвигаем индекс на длину подстроки
        }

        return count;
    }

}