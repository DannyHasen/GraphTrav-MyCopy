package GraphPackage;
import ADTPackage.*;
import java.util.Iterator; // Classes that implement various ADTs
/**
   A class that implements the ADT directed graph.
   @author Frank M. Carrano
   @author Timothy M. Henry
   @version 5.0
*/
public class DirectedGraph<T> implements GraphInterface<T>
{
	private DictionaryInterface<T, VertexInterface<T>> vertices;
	private int edgeCount;
	
	public DirectedGraph()
	{
		vertices = new LinkedDictionary<>();
		edgeCount = 0;
	} // end default constructor

/* Implementations of the graph operations go here. 
   . . . */
  
	@Override
	public boolean addVertex(T vertexLabel)
	{
		if (!vertices.contains(vertexLabel))
		{
			VertexInterface<T> newVertex = new Vertex<>(vertexLabel);
			vertices.add(vertexLabel, newVertex);
			return true;
		}
		return false;
	}

	@Override
	public boolean addEdge(T begin, T end, double edgeWeight)
	{
		VertexInterface<T> beginVertex = vertices.getValue(begin);
		VertexInterface<T> endVertex = vertices.getValue(end);
		if (beginVertex != null && endVertex != null && beginVertex.connect(endVertex, edgeWeight))
		{
			edgeCount++;
			return true;
		}
		return false;
	}

	@Override
	public boolean addEdge(T begin, T end)
	{
		return addEdge(begin, end, 0);
	}

	@Override
	public boolean hasEdge(T begin, T end)
	{
		VertexInterface<T> beginVertex = vertices.getValue(begin);
		if (beginVertex != null)
		{
			Iterator<VertexInterface<T>> neighbors = beginVertex.getNeighborIterator();
			while (neighbors.hasNext())
			{
				if (neighbors.next().getLabel().equals(end))
					return true;
			}
		}
		return false;
	}

	@Override
	public boolean isEmpty()
	{
		return vertices.isEmpty();
	}

	@Override
	public int getNumberOfVertices()
	{
		return vertices.getSize();
	}

	@Override
	public int getNumberOfEdges()
	{
		return edgeCount;
	}

	@Override
	public void clear()
	{
		vertices.clear();
		edgeCount = 0;
	}

	// GraphAlgorithmsInterface methods - minimal stubs
	@Override
	public QueueInterface<T> getBreadthFirstTraversal(T origin)
	{
		QueueInterface<T> result = new LinkedQueue<>();
		if (!vertices.contains(origin))
			return result;
		
		QueueInterface<T> queue = new LinkedQueue<>();
		queue.enqueue(origin);
		
		VertexInterface<T> originVertex = vertices.getValue(origin);
		originVertex.visit();
		
		while (!queue.isEmpty())
		{
			T currentLabel = queue.dequeue();
			result.enqueue(currentLabel);
			
			VertexInterface<T> current = vertices.getValue(currentLabel);
			Iterator<VertexInterface<T>> neighbors = current.getNeighborIterator();
			while (neighbors.hasNext())
			{
				VertexInterface<T> neighbor = neighbors.next();
				if (!neighbor.isVisited())
				{
					neighbor.visit();
					queue.enqueue(neighbor.getLabel());
				}
			}
		}
		
		return result;
	}

	@Override
	public QueueInterface<T> getDepthFirstTraversal(T origin)
	{
		QueueInterface<T> result = new LinkedQueue<>();
		if (!vertices.contains(origin))
			return result;
		
		StackInterface<T> stack = new LinkedStack<>();
		stack.push(origin);
		
		VertexInterface<T> originVertex = vertices.getValue(origin);
		originVertex.visit();
		
		while (!stack.isEmpty())
		{
			VertexInterface<T> current = vertices.getValue(stack.peek());
			VertexInterface<T> unvisited = current.getUnvisitedNeighbor();
			
			if (unvisited != null)
			{
				unvisited.visit();
				stack.push(unvisited.getLabel());
			}
			else
			{
				result.enqueue(stack.pop());
			}
		}
		
		return result;
	}

	@Override
	public StackInterface<T> getTopologicalOrder()
	{
		StackInterface<T> result = new LinkedStack<>();
		// Stub implementation
		return result;
	}

	@Override
	public int getShortestPath(T begin, T end, StackInterface<T> path)
	{
		// Stub implementation
		return 0;
	}

	@Override
	public double getCheapestPath(T begin, T end, StackInterface<T> path)
	{
		// Stub implementation
		return 0;
	}
  
} // end DirectedGraph
