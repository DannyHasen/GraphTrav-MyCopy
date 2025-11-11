package ADTPackage;

import java.util.LinkedList;

/**
 * A simple stack implementation using Java's LinkedList as the backing store.
 * Used to satisfy textbook-style StackInterface for graph traversals.
 */
public class LinkedStack<T> implements StackInterface<T>
{
    private LinkedList<T> data = new LinkedList<>();

    @Override
    public void push(T newEntry)
    {
        data.addLast(newEntry);
    }

    @Override
    public T pop()
    {
        if (isEmpty())
            return null;
        return data.removeLast();
    }

    @Override
    public T peek()
    {
        if (isEmpty())
            return null;
        return data.getLast();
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
