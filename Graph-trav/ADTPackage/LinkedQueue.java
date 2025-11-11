package ADTPackage;

import java.util.LinkedList;

/**
 * A simple queue implementation using Java's LinkedList as the backing store.
 * Used to satisfy textbook-style QueueInterface for graph traversals.
 */
public class LinkedQueue<T> implements QueueInterface<T>
{
    private LinkedList<T> data = new LinkedList<>();

    @Override
    public void enqueue(T newEntry)
    {
        data.addLast(newEntry);
    }

    @Override
    public T dequeue()
    {
        if (isEmpty())
            return null;
        return data.removeFirst();
    }

    @Override
    public T getFront()
    {
        if (isEmpty())
            return null;
        return data.getFirst();
    }

    @Override
    public boolean isEmpty()
    {
        return data.isEmpty();
    }

    @Override
    public int getSize()
    {
        return data.size();
    }

    @Override
    public void clear()
    {
        data.clear();
    }
}
