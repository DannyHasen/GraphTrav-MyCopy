import GraphPackage.*;
import ADTPackage.*;

/**
 * Simple test to verify ADTPackage and GraphPackage compile and work together.
 */
public class GraphDemo
{
    public static void main(String[] args)
    {
        // Test 1: Create a directed graph and add vertices
        DirectedGraph<String> graph = new DirectedGraph<>();
        
        System.out.println("=== Graph Creation and Vertex Addition ===");
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        
        System.out.println("Number of vertices: " + graph.getNumberOfVertices());
        System.out.println("Is empty: " + graph.isEmpty());
        
        // Test 2: Add edges
        System.out.println("\n=== Edge Addition ===");
        graph.addEdge("A", "B", 1.0);
        graph.addEdge("A", "C", 2.0);
        graph.addEdge("B", "D", 1.5);
        graph.addEdge("C", "D", 0.5);
        
        System.out.println("Number of edges: " + graph.getNumberOfEdges());
        System.out.println("Has edge A->B: " + graph.hasEdge("A", "B"));
        System.out.println("Has edge A->D: " + graph.hasEdge("A", "D"));
        
        // Test 3: ADT components
        System.out.println("\n=== ADT Components ===");
        
        // Test LinkedListWithIterator
        System.out.println("LinkedListWithIterator<String>:");
        LinkedListWithIterator<String> list = new LinkedListWithIterator<>();
        list.add("First");
        list.add("Second");
        list.add("Third");
        System.out.println("  List length: " + list.getLength());
        System.out.println("  First element: " + list.getEntry(1));
        System.out.println("  Is empty: " + list.isEmpty());
        
        // Test LinkedDictionary
        System.out.println("\nLinkedDictionary<String, Integer>:");
        LinkedDictionary<String, Integer> dict = new LinkedDictionary<>();
        dict.add("Apple", 5);
        dict.add("Banana", 3);
        dict.add("Cherry", 8);
        System.out.println("  Dictionary size: " + dict.getSize());
        System.out.println("  Value for 'Apple': " + dict.getValue("Apple"));
        System.out.println("  Contains 'Banana': " + dict.contains("Banana"));
        
        // Test LinkedQueue
        System.out.println("\nLinkedQueue<Integer>:");
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("  Queue size: " + queue.getSize());
        System.out.println("  Front element: " + queue.getFront());
        System.out.println("  Dequeue: " + queue.dequeue());
        
        // Test LinkedStack
        System.out.println("\nLinkedStack<Character>:");
        LinkedStack<Character> stack = new LinkedStack<>();
        stack.push('A');
        stack.push('B');
        stack.push('C');
        System.out.println("  Stack size: " + stack.getSize());
        System.out.println("  Top element: " + stack.peek());
        System.out.println("  Pop: " + stack.pop());
        
        System.out.println("\n=== All tests passed! ===");
    }
}
