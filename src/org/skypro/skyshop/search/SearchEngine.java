package org.skypro.skyshop.search;

import org.skypro.skyshop.exception.BestResultNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/**
 * Движок для поиска по объектам типа Searchable.
 */
public class SearchEngine {
    private final List<Searchable> searchableItems;

    public SearchEngine() {
        this.searchableItems = new ArrayList<>();
    }

    public void add(Searchable item) {
        if (item == null) {
            throw new IllegalArgumentException("Нельзя добавить null");
        }
        searchableItems.add(item);
    }

    public TreeMap<String, Searchable> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new TreeMap<>();
        }

        TreeMap<String, Searchable> results = new TreeMap<>();
        
        for (Searchable item : searchableItems) {
            if (item.getSearchTerm().toLowerCase()
                    .contains(query.toLowerCase())) {
                results.put(item.getName(), item);
            }
        }
        
        return results;
    }

    public Searchable findBestMatch(String search) throws BestResultNotFoundException {
        if (search == null || search.trim().isEmpty()) {
            throw new BestResultNotFoundException("Не найдено подходящего результата для запроса: '" + search + "'");
        }

        Searchable bestMatch = null;
        int maxCount = 0;

        for (Searchable item : searchableItems) {
            String searchTerm = item.getSearchTerm();

            int count = countOccurrences(searchTerm.toLowerCase(), search.toLowerCase());

            if (count > maxCount) {
                maxCount = count;
                bestMatch = item;
            }
        }

        if (bestMatch == null) {
            throw new BestResultNotFoundException("Не найдено подходящего результата для запроса: '" + search + "'");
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