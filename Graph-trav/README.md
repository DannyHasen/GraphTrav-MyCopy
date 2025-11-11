# Graph Traversal Project with ADTPackage

This project demonstrates a working implementation of graph data structures integrated with a reusable ADTPackage (Abstract Data Type Package) containing fundamental data structures.

## Project Structure

```
Graph-trav/
├── ADTPackage/                 # Abstract Data Types package
│   ├── DictionaryInterface.java      # Key-value store interface
│   ├── LinkedDictionary.java         # HashMap-backed implementation
│   ├── ListInterface.java            # List ADT interface
│   ├── ListWithIteratorInterface.java # List with iterator support
│   ├── ListWithListIteratorInterface.java
│   ├── LinkedListWithIterator.java   # ArrayList-backed list implementation
│   ├── QueueInterface.java           # Queue ADT interface
│   ├── LinkedQueue.java              # LinkedList-backed queue
│   ├── StackInterface.java           # Stack ADT interface
│   └── LinkedStack.java              # LinkedList-backed stack
│
├── GraphPackage/               # Graph data structures
│   ├── BasicGraphInterface.java       # Basic graph operations
│   ├── GraphInterface.java           # Full graph interface (extends GraphAlgorithmsInterface)
│   ├── GraphAlgorithmsInterface.java  # Graph traversal/algorithms
│   ├── DirectedGraph.java            # Directed graph implementation
│   ├── Vertex.java                   # Vertex class with edges
│   ├── VertexInterface.java          # Vertex interface
│
├── Heap Data Structures
│   ├── MaxHeapInterface.java         # Max heap interface
│   ├── MaxHeap.java                  # Max heap implementation
│   ├── PriorityQueueInterface.java    # Priority queue interface
│   └── HeapPriorityQueue.java        # Priority queue via max heap
│
└── GraphDemo.java              # Demo/test file
```

## Compilation

### From Command Line (Windows PowerShell)

Compile all source files:
```powershell
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d bin $files
```

Or manually specify all files:
```powershell
javac -d bin ADTPackage\*.java GraphPackage\*.java MaxHeap.java HeapPriorityQueue.java MaxHeapInterface.java PriorityQueueInterface.java
```

### Running the Demo

After compilation, run the GraphDemo to verify everything works:

```powershell
java -cp bin GraphDemo
```

Expected output:
```
=== Graph Creation and Vertex Addition ===
Number of vertices: 4
Is empty: false
...
=== All tests passed! ===
```

## ADTPackage Components

### LinkedListWithIterator<T>
- ArrayList-backed implementation of `ListWithIteratorInterface<T>`
- Supports all standard list operations: add, remove, replace, getEntry, etc.
- Implements both `Iterable<T>` and `Iterator<T>` interfaces

### LinkedDictionary<K, V>
- HashMap-backed key-value store implementing `DictionaryInterface<K, V>`
- Methods: add, remove, getValue, contains, getKeyIterator, getValueIterator, etc.
- Used by DirectedGraph for vertex storage

### LinkedQueue<T>
- LinkedList-backed FIFO queue implementing `QueueInterface<T>`
- Methods: enqueue, dequeue, getFront, isEmpty, getSize, clear

### LinkedStack<T>
- LinkedList-backed LIFO stack implementing `StackInterface<T>`
- Methods: push, pop, peek, isEmpty, getSize, clear

### MaxHeap<T>
- Array-backed max heap for Comparable elements
- Full implementation with percolate-up/down for add/removeMax operations
- Used by HeapPriorityQueue

### HeapPriorityQueue<T>
- Priority queue implemented via MaxHeap
- Delegates to MaxHeap for all operations

## GraphPackage Components

### Vertex<T>
- Generic vertex with label, visited status, cost, and predecessor tracking
- Manages edges to neighbor vertices with weights
- Provides neighbor and weight iterators

### DirectedGraph<T>
- Generic directed graph implementation
- Stores vertices in a LinkedDictionary
- Tracks edge count
- Graph operations: addVertex, addEdge, hasEdge, isEmpty, getNumberOfVertices, getNumberOfEdges, clear
- Graph algorithms (stubs): getBreadthFirstTraversal, getDepthFirstTraversal, getTopologicalOrder, getShortestPath, getCheapestPath

## Usage Example

```java
import GraphPackage.*;
import ADTPackage.*;

public class Example {
    public static void main(String[] args) {
        // Create a graph
        DirectedGraph<String> graph = new DirectedGraph<>();
        
        // Add vertices
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        
        // Add weighted edges
        graph.addEdge("A", "B", 1.0);
        graph.addEdge("B", "C", 2.0);
        graph.addEdge("A", "C", 3.5);
        
        // Query graph
        System.out.println("Vertices: " + graph.getNumberOfVertices());
        System.out.println("Edges: " + graph.getNumberOfEdges());
        
        // Use ADTs
        LinkedListWithIterator<String> list = new LinkedListWithIterator<>();
        list.add("Item1");
        list.add("Item2");
        System.out.println("List size: " + list.getLength());
    }
}
```

## Compilation with IDE (VS Code)

1. **Configure Source Folders**: Ensure `.vscode/settings.json` includes:
   ```json
   {
       "java.project.sourcePaths": [".", "ADTPackage", "GraphPackage"],
       "java.project.outputPath": "bin"
   }
   ```

2. **Use Test Explorer**: Right-click on test files and select "Run Test" or press Ctrl+Shift+P to run Java files.

3. **Manual Compile**: Open terminal and run the PowerShell commands above.

## Key Design Decisions

1. **ArrayList-backed LinkedListWithIterator**: While the textbook uses a linked node approach, an ArrayList provides simpler, working functionality for this project without incomplete implementations.

2. **HashMap-backed LinkedDictionary**: Provides O(1) average-case lookups, essential for efficient graph vertex storage.

3. **LinkedList-backed Queue/Stack**: Java's LinkedList is well-optimized and provides the FIFO/LIFO semantics required by the interfaces.

4. **Minimal MaxHeap implementation**: Includes percolate-up (add) and percolate-down (removeMax) operations sufficient for priority queues and heap operations.

5. **Graph algorithm stubs**: Breadth-first and depth-first traversal are partially implemented; topological sort and shortest-path methods are stubs and can be completed as needed.

## Testing

Run `GraphDemo.java` to verify all components work together:

```powershell
javac -d bin -cp bin GraphDemo.java
java -cp bin GraphDemo
```

All tests should pass with expected output showing working ADT and Graph operations.

## Future Enhancements

- Implement remaining graph algorithms (topological sort, Dijkstra's shortest path, Bellman-Ford)
- Add more comprehensive test cases
- Implement full LinkedListWithIterator using linked nodes (currently ArrayList-backed)
- Add graph visualization or file I/O for loading/saving graphs
