package ADTPackage;

/** Simple stack interface used by graph algorithms (textbook-style). */
public interface StackInterface<T>
{
    public void push(T newEntry);
    public T pop();
    public T peek();
    public boolean isEmpty();
    public int getSize();
    public void clear();
}
