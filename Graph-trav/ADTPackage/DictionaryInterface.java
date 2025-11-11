package ADTPackage;

import java.util.Iterator;

/**
   An interface for a dictionary with distinct search keys.
   Search keys and associated values are not null.
   @author Frank M. Carrano
   @author Timothy M. Henry
   @version 5.0
*/
public interface DictionaryInterface<K, V>
{
   public V add(K key, V value);
   public V remove(K key);
   public V getValue(K key);
   public boolean contains(K key);
   public Iterator<K> getKeyIterator();
   public Iterator<V> getValueIterator();
   public boolean isEmpty();
   public int getSize();
   public void clear();
}
