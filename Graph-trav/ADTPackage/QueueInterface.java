package ADTPackage;

/** Simple queue interface used by graph algorithms (textbook-style). */
public interface QueueInterface<T>
{
    public void enqueue(T newEntry);
    public T dequeue();
    public T getFront();
    public boolean isEmpty();
    public int getSize();
    public void clear();
}
