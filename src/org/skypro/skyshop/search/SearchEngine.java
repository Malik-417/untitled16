package org.skypro.skyshop.search;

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
}
