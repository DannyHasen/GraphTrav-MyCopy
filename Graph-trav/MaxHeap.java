import java.util.Arrays;
/**
   A class that implements the ADT maxheap by using an array.
 
   @author Frank M. Carrano
   @author Timothy M. Henry
   @version 5.0
*/
public final class MaxHeap<T extends Comparable<? super T>>
             implements MaxHeapInterface<T>
{
   private T[] heap;      // Array of heap entries; ignore heap[0]
   private int lastIndex; // Index of last entry and number of entries
   private boolean integrityOK = false;
	private static final int DEFAULT_CAPACITY = 25;
	private static final int MAX_CAPACITY = 10000;
   
   public MaxHeap()
   {
      this(DEFAULT_CAPACITY); // Call next constructor
   } // end default constructor
   
   public MaxHeap(int initialCapacity)
   {
      // Is initialCapacity too small?
      if (initialCapacity < DEFAULT_CAPACITY)
         initialCapacity = DEFAULT_CAPACITY;
      else // Is initialCapacity too big?
         checkCapacity(initialCapacity);
      
      // The cast is safe because the new array contains null entries
      @SuppressWarnings("unchecked")
      T[] tempHeap = (T[])new Comparable[initialCapacity + 1];
      heap = tempHeap;
      lastIndex = 0;
      integrityOK = true;
   } // end constructor

   

   public void add(T newEntry)
   {
      checkIntegrity();
      int newIndex = lastIndex + 1;
      if (newIndex >= heap.length)
         ensureCapacity();
      heap[newIndex] = newEntry;
      lastIndex = newIndex;
      // percolate up
      int parentIndex = newIndex / 2;
      int currentIndex = newIndex;
      while (parentIndex > 0 && heap[currentIndex].compareTo(heap[parentIndex]) > 0)
      {
         T temp = heap[parentIndex];
         heap[parentIndex] = heap[currentIndex];
         heap[currentIndex] = temp;
         currentIndex = parentIndex;
         parentIndex = currentIndex / 2;
      }
   } // end add

   public T removeMax()
   {
      checkIntegrity();
      T root = null;
      if (lastIndex >= 1)
      {
         root = heap[1];
         heap[1] = heap[lastIndex];
         heap[lastIndex] = null;
         lastIndex--;
         // percolate down
         int index = 1;
         while (index * 2 <= lastIndex)
         {
            int largerChildIndex = index * 2;
            if (largerChildIndex + 1 <= lastIndex && heap[largerChildIndex + 1].compareTo(heap[largerChildIndex]) > 0)
               largerChildIndex++;
            if (heap[index].compareTo(heap[largerChildIndex]) < 0)
            {
               T temp = heap[index];
               heap[index] = heap[largerChildIndex];
               heap[largerChildIndex] = temp;
               index = largerChildIndex;
            }
            else
               break;
         }
      }
      return root;
   } // end removeMax

   public T getMax()
   {
		checkIntegrity();
      T root = null;
      if (!isEmpty())
         root = heap[1];
      return root;
   } // end getMax

   public boolean isEmpty()
   {
      return lastIndex < 1;
   } // end isEmpty

   public int getSize()
   {
      return lastIndex;
   } // end getSize

   public void clear()
   {
		checkIntegrity();
      while (lastIndex > -1)
      {
         heap[lastIndex] = null;
         lastIndex--;
      } // end while
      lastIndex = 0;
   } // end clear
   
   // Ensure the internal array has capacity for at least one more element
   private void ensureCapacity()
   {
      int newCapacity = heap.length * 2;
      if (newCapacity > MAX_CAPACITY)
         throw new IllegalStateException("Attempt to create a heap whose capacity exceeds allowed maximum");
      heap = Arrays.copyOf(heap, newCapacity);
   }

   // Checks that the requested capacity is within allowed bounds
   private void checkCapacity(int capacity)
   {
      if (capacity > MAX_CAPACITY)
         throw new IllegalStateException("Attempt to create a heap whose capacity exceeds allowed maximum");
   }

   // Basic integrity check used in textbook implementations
   private void checkIntegrity()
   {
      if (!integrityOK)
         throw new SecurityException("MaxHeap object is corrupt");
   }
// Private methods
// . . .
} // end MaxHeap
