import java.util.LinkedList;

public class MyHashMap<K, V> implements MyMap<K, V> {

    private static final int DEFAULT_INITIAL_CAPACITY = 4;
    private static final int MAXIMUM_CAPACITY = 1 << 30;
    private static final float DEFAULT_MAX_LOAD_FACTOR = 0.75f;

    private LinkedList<Entry<K, V>>[] table;
    private int capacity;
    private int size;
    private float loadFactorThreshold;

    public MyHashMap() {
        this(DEFAULT_INITIAL_CAPACITY, DEFAULT_MAX_LOAD_FACTOR);
    }

    public MyHashMap(int initialCapacity, float loadFactorThreshold) {
        this.capacity = initialCapacity;
        this.loadFactorThreshold = loadFactorThreshold;
        table = new LinkedList[capacity];
    }

    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private int hash(int hashCode) {
        return Math.abs(hashCode) % capacity;
    }

    @Override
    public V put(K key, V value) {
        if (key == null) return null;

        if (size >= capacity * loadFactorThreshold) {
            rehash();
        }

        int bucketIndex = hash(key.hashCode());
        if (table[bucketIndex] == null)
            table[bucketIndex] = new LinkedList<>();

        for (Entry<K, V> entry : table[bucketIndex]) {
            if (entry.key.equals(key)) {
                V old = entry.value;
                entry.value = value;
                return old;
            }
        }

        table[bucketIndex].add(new Entry<>(key, value));
        size++;
        return value;
    }

    @Override
    public V get(K key) {
        int bucketIndex = hash(key.hashCode());
        LinkedList<Entry<K, V>> bucket = table[bucketIndex];

        if (bucket != null) {
            for (Entry<K, V> entry : bucket)
                if (entry.key.equals(key))
                    return entry.value;
        }
        return null;
    }

    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    @Override
    public boolean containsValue(V value) {
        for (LinkedList<Entry<K, V>> bucket : table) {
            if (bucket != null) {
                for (Entry<K, V> entry : bucket) {
                    if (entry.value.equals(value))
                        return true;
                }
            }
        }
        return false;
    }

    @Override
    public void remove(K key) {
        int bucketIndex = hash(key.hashCode());
        LinkedList<Entry<K, V>> bucket = table[bucketIndex];

        if (bucket != null) {
            bucket.removeIf(entry -> entry.key.equals(key));
            size--;
        }
    }

    @Override
    public int size() {
        return size;
    }

    private void rehash() {
        LinkedList<Entry<K, V>>[] oldTable = table;

        capacity *= 2;
        if (capacity > MAXIMUM_CAPACITY)
            capacity = MAXIMUM_CAPACITY;

        table = new LinkedList[capacity];
        size = 0;

        for (LinkedList<Entry<K, V>> bucket : oldTable) {
            if (bucket != null) {
                for (Entry<K, V> entry : bucket) {
                    put(entry.key, entry.value);
                }
            }
        }
    }
}
