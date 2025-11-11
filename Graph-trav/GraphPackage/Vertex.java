package GraphPackage;
import ADTPackage.*;
import java.util.Iterator;
/**
 A class of vertices for a graph.
 @author Frank M. Carrano
 @author Timothy M. Henry
 @version 5.0
 */
class Vertex<T> implements VertexInterface<T>
{
   private T label;
   private ListWithIteratorInterface<Edge> edgeList; // Edges to neighbors
   private boolean visited;                          // True if visited
   private VertexInterface<T> previousVertex;        // On path to this vertex
   private double cost;                              // Of path to this vertex
   
   public Vertex(T vertexLabel)
   {
      label = vertexLabel;
      edgeList = new LinkedListWithIterator<>();
      visited = false;
      previousVertex = null;
      cost = 0;
   } // end constructor

   @Override public T getLabel()
   {
      return label;
   }

   @Override public void visit()
   {
      visited = true;
   }

   @Override public void unvisit()
   {
      visited = false;
   }

   @Override public boolean isVisited()
   {
      return visited;
   }

   @Override public boolean connect(VertexInterface<T> endVertex, double edgeWeight)
   {
      edgeList.add(new Edge(endVertex, edgeWeight));
      return true;
   }

   @Override public boolean connect(VertexInterface<T> endVertex)
   {
      edgeList.add(new Edge(endVertex));
      return true;
   }

   @Override public Iterator<VertexInterface<T>> getNeighborIterator()
   {
      return new NeighborIterator();
   }

   @Override public Iterator<Double> getWeightIterator()
   {
      return new WeightIterator();
   }

   @Override public boolean hasNeighbor()
   {
      return !edgeList.isEmpty();
   }

   @Override public VertexInterface<T> getUnvisitedNeighbor()
   {
      Iterator<VertexInterface<T>> neighbors = getNeighborIterator();
      while (neighbors.hasNext())
      {
         VertexInterface<T> neighbor = neighbors.next();
         if (!neighbor.isVisited())
            return neighbor;
      }
      return null;
   }

   @Override public void setPredecessor(VertexInterface<T> predecessor)
   {
      previousVertex = predecessor;
   }

   @Override public VertexInterface<T> getPredecessor()
   {
      return previousVertex;
   }

   @Override public boolean hasPredecessor()
   {
      return previousVertex != null;
   }

   @Override public void setCost(double newCost)
   {
      cost = newCost;
   }

   @Override public double getCost()
   {
      return cost;
   }

/* Implementations of the vertex operations go here.
   . . . */

   private class NeighborIterator implements Iterator<VertexInterface<T>>
   {
      private Iterator<Edge> edgeIterator = edgeList.getIterator();

      @Override public boolean hasNext()
      {
         return edgeIterator.hasNext();
      }

      @Override public VertexInterface<T> next()
      {
         Edge edge = edgeIterator.next();
         return edge.getEndVertex();
      }
   }

   private class WeightIterator implements Iterator<Double>
   {
      private Iterator<Edge> edgeIterator = edgeList.getIterator();

      @Override public boolean hasNext()
      {
         return edgeIterator.hasNext();
      }

      @Override public Double next()
      {
         Edge edge = edgeIterator.next();
         return edge.getWeight();
      }
   }

   protected class Edge
   {
      private VertexInterface<T> vertex; // Vertex at end of edge
      private double weight;
      
      protected Edge(VertexInterface<T> endVertex, double edgeWeight)
      {
         vertex = endVertex;
         weight = edgeWeight;
      } // end constructor
      
      protected Edge(VertexInterface<T> endVertex)
      {
         vertex = endVertex;
         weight = 0;
      } // end constructor

      protected VertexInterface<T> getEndVertex()
      {
         return vertex;
      } // end getEndVertex
      
      protected double getWeight()
      {
         return weight; 
      } // end getWeight
   } // end Edge
} // end Vertex
