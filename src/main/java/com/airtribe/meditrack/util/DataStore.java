package com.airtribe.meditrack.util;

import java.util.*;
import java.util.function.Predicate;

public class DataStore<T> {
    private Map<String, T> store = new HashMap<>();

    public void add(String id, T item) { store.put(id, item); }
    public void update(String id, T item) { store.put(id, item); }
    public T findById(String id) { return store.get(id); }
    public List<T> getAll() { return new ArrayList<>(store.values()); }
    public void remove(String id) { store.remove(id); }
    public List<T> find(Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : store.values()) {
            if (predicate.test(item)) result.add(item);
        }
        return result;
    }
}
