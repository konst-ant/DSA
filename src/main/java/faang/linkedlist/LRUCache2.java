package faang.linkedlist;

import java.util.HashMap;
import java.util.Map;

/**
 * Write LRUCache w/o using Java LinkedHashMap class - from scratch
 *
 * The idea: (same is LinkedHashMap) - under the hood the HashMap and DoublyLinkedList to maintain elements
 * in order of their last access (create)
 *
 * List needs to be Doubly Linked as we will be adding last accessed into the tail, and throwing away stales from the head.
 *
 * List element will be holding ListNode(s), so that after lookup in HashMap we get ListNode - able to unlink it straight away with
 * complexity O(1). Compare this with situation if we were storing K keys in the list - that would be bad design cuz it will
 * require search through the list by key with complexity O(n).
 */
public class LRUCache2<K, V> {

    private final int capacity;
    private final Map<K, ListNode<K, V>> map;

    private final ListNode<K, V> sentinelHead;
    private final ListNode<K, V> sentinelTail;


    public LRUCache2(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }

        this.capacity = capacity;
        map = new HashMap<>((int) (capacity / 0.75) + 1, 0.75f);
        sentinelHead = new ListNode<>();
        sentinelTail = new ListNode<>();
        sentinelHead.next = sentinelTail;
        sentinelTail.prev = sentinelHead;
    }

    private static class ListNode<K, V> {
        ListNode<K, V> next;
        ListNode<K, V> prev;
        K key;
        V value;

        public ListNode() {
        }

        public ListNode(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public void put(K key, V value) {
        assert key != null && value != null;

        ListNode<K, V> found = map.get(key);
        if (found != null) {
            found.value = value;
            listMoveToTail(found);
        } else {
            ListNode<K, V> newNode = new ListNode<>(key, value);
            map.put(key, newNode);
            listAddToTail(newNode);
        }
    }

    public V get(K key) {
        assert key != null;
        ListNode<K, V> found = map.get(key);
        if (found != null) {
            listMoveToTail(found);
            return found.value;
        } else {
            return null;
        }
    }

    public void evict(K key) {
        assert key != null;
        ListNode<K, V> node = map.get(key);
        if (node != null) {
            remove(node);
        }
    }

    public void clear() {
        map.clear();
        sentinelHead.next = sentinelTail;
        sentinelTail.prev = sentinelHead;
    }

    private void listMoveToTail(ListNode<K, V> found) {
        found.prev.next = found.next;
        found.next.prev = found.prev;

        found.prev = sentinelTail.prev;
        found.prev.next = found;

        found.next = sentinelTail;
        sentinelTail.prev = found;

        maintainLength();
    }

    private void listAddToTail(ListNode<K,V> newNode) {
        newNode.next = sentinelTail;
        newNode.prev = sentinelTail.prev;
        sentinelTail.prev.next = newNode;
        sentinelTail.prev = newNode;

        maintainLength();
    }

    private void maintainLength() {
        if (map.size() > capacity) {
            remove(sentinelHead.next);
        }
    }

    private void remove(ListNode<K, V> node) {
        node.next.prev = node.prev;
        node.prev.next = node.next;

        map.remove(node.key);
    }
}
