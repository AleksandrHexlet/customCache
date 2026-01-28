package ru.sber;

import java.util.*;

public class CacheHashMap {
    /**
     * HashMap для хранения kэша по ключу.
     */
    private Map<Integer, String> memory = new HashMap<>();

    /**
     * Deque для хранения ключей.
     * Необходим для удаления самого старого элемента из кэша по ключу
     */
    private Deque<Integer> saveKeys = new ArrayDeque<>();

    /**
     * Метод для получения значения по ключу.
     * @param key ключ
     * @return значение по ключу
     */
    public String get(String key) {
        return memory.get(key.hashCode());
    }

    /**
     * Метод для добавления значения в кэш.
     * @param value значение
     */
    public void addCache(String value) {
        Integer key = value.hashCode();
        saveKeys.addFirst(key);
        if (memory.size() > 4) {
            memory.remove(saveKeys.removeLast());
            memory.put(key, value);
            return;
        }
        memory.put(key, value);
    }
};

