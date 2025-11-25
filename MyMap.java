public interface MyMap<K, V> {

public V put(K key, V value);

    public V get(K key);

    public boolean containsKey(K key);

    public void remove(K key);

    public int size();

}