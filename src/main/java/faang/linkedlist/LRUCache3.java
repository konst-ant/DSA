package faang.linkedlist;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache3<K, V> extends LinkedHashMap<K, V> {

    private final int capacity;

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return this.size() > capacity;
    }

    public LRUCache3(int capacity) {
        // set the LinkedHashMap big enough to hold `capacity` elements w/o extension
        super((int) (capacity / 0.75) + 1, 0.75f, true);
        this.capacity = capacity;
    }

    public void evict(K key) {
        remove(key);
    }
}
