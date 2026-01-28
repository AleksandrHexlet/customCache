package ru.sber;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Кэш на основе LinkedHashMap
 */
public class CacheLinkedHashMap {
    /**
     * @param MAX_SIZE максимальный размер кэша
     */
    final int MAX_SIZE = 4;
    /**
     * @param accessOrder со значением true позволяет удалить самую старую запись
     */
    LinkedHashMap<Integer, String> memory = new LinkedHashMap<Integer, String>(5, 0.75f,
            true) {
        /**
         * Переопределение метода, который удаляет самую старую запись.
         * Если новая запись приводит к превышению лимита, удаляется самая старая запись.
         */
        @Override
        public boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
            return size() > MAX_SIZE;
        }
    };

    /**
     * Метод возвращает значение по ключу
     * @param key ключ
     * @return значение по ключу
     */
    public String get(String key) {
        return memory.get(key.hashCode());
    }

    /**
     * Метод добавляет значение в кэш
     * @param value значение для добавления в кэш
     */
    public void addCache(String value) {
        memory.put(value.hashCode(), value);
    }
}
