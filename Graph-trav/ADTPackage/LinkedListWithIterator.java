package ADTPackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 A compact, working implementation of the textbook ListWithIteratorInterface
 backed by an ArrayList. This replaces the unfinished linked-node version so
 the rest of the project can compile and run while keeping the ADT contract.
*/
public class LinkedListWithIterator<T> implements ListWithIteratorInterface<T>
{
    private final List<T> data;

    public LinkedListWithIterator()
    {
        data = new ArrayList<>();
    }

    // ListInterface methods
    @Override
    public void add(T newEntry)
    {
        data.add(newEntry);
    }

    @Override
    public void add(int newPosition, T newEntry)
    {
        if (newPosition < 1 || newPosition > data.size() + 1)
            throw new IndexOutOfBoundsException("Invalid position");
        data.add(newPosition - 1, newEntry);
    }

    @Override
    public T remove(int givenPosition)
    {
        if (givenPosition < 1 || givenPosition > data.size())
            throw new IndexOutOfBoundsException("Invalid position");
        return data.remove(givenPosition - 1);
    }

    @Override
    public void clear()
    {
        data.clear();
    }

    @Override
    public T replace(int givenPosition, T newEntry)
    {
        if (givenPosition < 1 || givenPosition > data.size())
            throw new IndexOutOfBoundsException("Invalid position");
        return data.set(givenPosition - 1, newEntry);
    }

    @Override
    public T getEntry(int givenPosition)
    {
        if (givenPosition < 1 || givenPosition > data.size())
            throw new IndexOutOfBoundsException("Invalid position");
        return data.get(givenPosition - 1);
    }

    @Override
    public T[] toArray()
    {
        // This cast is safe for the purposes of the textbook examples
        @SuppressWarnings("unchecked")
        T[] array = (T[]) data.toArray(new Object[0]);
        return array;
    }

    @Override
    public boolean contains(T anEntry)
    {
        return data.contains(anEntry);
    }

    @Override
    public int getLength()
    {
        return data.size();
    }

    @Override
    public boolean isEmpty()
    {
        return data.isEmpty();
    }

    // Iterable / Iterator methods
    @Override
    public Iterator<T> iterator()
    {
        return data.iterator();
    }

    @Override
    public Iterator<T> getIterator()
    {
        return iterator();
    }
}



