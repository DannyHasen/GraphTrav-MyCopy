package ADTPackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/** A simple dictionary implementation backed by HashMap to satisfy the
    textbook DictionaryInterface contract for compile/run purposes. */
public class LinkedDictionary<K, V> implements DictionaryInterface<K, V>
{
    private final Map<K, V> map;

    public LinkedDictionary()
    {
        map = new HashMap<>();
    }

    public V add(K key, V value)
    {
        return map.put(key, value);
    }

    public V remove(K key)
    {
        return map.remove(key);
    }

    public V getValue(K key)
    {
        return map.get(key);
    }

    public boolean contains(K key)
    {
        return map.containsKey(key);
    }

    public Iterator<K> getKeyIterator()
    {
        return map.keySet().iterator();
    }

    public Iterator<V> getValueIterator()
    {
        return map.values().iterator();
    }

    public boolean isEmpty()
    {
        return map.isEmpty();
    }

    public int getSize()
    {
        return map.size();
    }

    public void clear()
    {
        map.clear();
    }
}
