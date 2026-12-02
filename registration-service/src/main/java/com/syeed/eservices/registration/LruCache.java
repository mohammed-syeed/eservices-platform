package com.syeed.eservices.registration;

import java.util.*;

public class LruCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    public LruCache(int capacity) {
        super(16, 0.75f, true);          // true = access order
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;        // too big? → drop the least recently used
    }

    public static void main(String[] args) {
        LruCache<String, String> cache = new LruCache<>(3);   // room for only 3
        cache.put("A", "Apple");
        cache.put("B", "Banana");
        cache.put("C", "Cherry");
        System.out.println("Full      : " + cache.keySet());

        cache.get("A");                  // use A
        System.out.println("Used A    : " + cache.keySet());

        cache.put("D", "Date");          // no room! someone must go...
        System.out.println("Added D   : " + cache.keySet());
    }
}