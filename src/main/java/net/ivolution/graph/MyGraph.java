package net.ivolution.graph;

// Author: Ivaylo Kozhuharov

import java.util.ArrayList;
import java.util.Iterator;

public class MyGraph <E extends Comparable<E>> implements Iterable<E>, NavigableGraph<E>
{
   
   private MyBinarySearchTree<GraphNode> nodes;
   private int expectedEdges = 16;
   
   public MyGraph() {
      nodes = new MyBinarySearchTree<GraphNode>(true);
   }
   
   public MyGraph(int expectedEdges) {
      nodes = new MyBinarySearchTree<GraphNode>(true);
      this.expectedEdges = expectedEdges;
   }
   
   
   
   
   //NODE METHODS
   public boolean addNode(E node) {
      
      if(node == null) {
         return false;
      }
      
      GraphNode tempNode = new GraphNode(node);
      
      if(nodes.find(tempNode) != null) {
         return false;
      }
      
      if(nodes.isEmpty()) {
         nodes.add(tempNode);
         return true;
      }
      
      nodes.add(tempNode);
      return true;
      
   }
   
   public E hasNode(E node) {
      if(node == null) {
         return null;
      }
      GraphNode tempNode = nodes.find(new GraphNode(node));
      if(tempNode == null) {
         return null;
      }
      return tempNode.item;
   }
   
   public E removeNode(E node) {
      if(node == null) {
         return null;
      }
      
      GraphNode tempNode = nodes.find(new GraphNode(node));
      
      if(tempNode == null) {
         return null;
      }
      
      for(int br = 0; br < tempNode.neighbors.size(); br++) {
         MyArrayList tempNeighbors = tempNode.neighbors.get(br).neighbors;
         tempNeighbors.remove(tempNeighbors.indexOf(tempNode));
      }
      
      nodes.remove(tempNode);
      
      return tempNode.item;
      
   }
   
   
   
   
   //EDGE METHODS
   public boolean addEdge(E a, E b) {
      if(a == null || b == null) {
         return false;
      }
      
      GraphNode tempA = nodes.find(new GraphNode(a));
      GraphNode tempB = nodes.find(new GraphNode(b));
      
      if(tempA == null || tempB == null) {
         return false;
      }
      
      if(tempA.neighbors.contains(tempB)) {
         return false;
      }
      
      tempA.neighbors.insert(tempB, tempA.neighbors.size());
      tempB.neighbors.insert(tempA, tempB.neighbors.size());
      
      return true;
      
   }
   
   public boolean hasEdge(E a, E b) {
      if(a == null || b == null) {
         return false;
      }
      
      GraphNode tempA = nodes.find(new GraphNode(a));
      GraphNode tempB = nodes.find(new GraphNode(b));
      
      if(tempA == null || tempB == null) {
         return false;
      }
      
      if(tempA.neighbors.contains(tempB)) {
         return true;
      }
      
      return false;
   }
   
   public boolean removeEdge(E a, E b) {
      if(a == null || b == null) {
         return false;
      }
      
      GraphNode tempA = nodes.find(new GraphNode(a));
      GraphNode tempB = nodes.find(new GraphNode(b));
      
      if(tempA == null || tempB == null) {
         return false;
      }
      
      if(tempA.neighbors.contains(tempB)) {
         tempA.neighbors.remove(tempA.neighbors.indexOf(tempB));
         tempB.neighbors.remove(tempB.neighbors.indexOf(tempA));
         return true;
      }
      
      return false;
      
   }
   
   
   
   public void setAllTags(int tag) {
      Iterator<GraphNode> itr = nodes.iterator();
      
      while(itr.hasNext()) {
         itr.next().tag = tag;
      }
   }
   
   
   public E getRandom() {
      return nodes.getRandom().item;
   }
   
   
   @Override
   public String toString() {
      return nodes.toString();
   }
   
   
   //Node is a class that holds the value of each node, and a referance to each of its neigbors
   class GraphNode implements Comparable<GraphNode>, Node<E>{
      
      private E item;
      private MyArrayList<GraphNode> neighbors;
      private int tag;
      
      public GraphNode(E item)
      {
         this.item = item;
         neighbors = new MyArrayList<GraphNode>(expectedEdges);
         tag = 0;
      }
      
      @Override
      public int compareTo(GraphNode o)
      {
         return item.compareTo(o.item);
      }
      
      @Override
      public String toString() {
         StringBuilder output = new StringBuilder();
         output.append(item).append(" : [");
         for(int br = 0; br < neighbors.size(); br++) {
            output.append(neighbors.get(br).item);
            if(br < neighbors.size()-1) {
               output.append(", ");
            }
         }
         output.append("]");
         return output.toString();
      }

      @Override
      public E getItem()
      {
         return item;
      }

      @Override
      public ArrayList<Node<E>> getNeighbors()
      {
         ArrayList<Node<E>> neighborList = new ArrayList<Node<E>>(neighbors.size());
         for(int br = 0; br < neighbors.size(); br++) {
            neighborList.add(neighbors.get(br));
         }
         return neighborList;
      }

      @Override
      public boolean hasEdge(E a)
      {
         return neighbors.contains(new GraphNode(a));
      }

      @Override
      public Node<E> getNeighbor(E a)
      {
         for(int br = 0; br < neighbors.size(); br++) {
            GraphNode tempNode = neighbors.get(br);
            if(a.equals(tempNode.item)) {
               return tempNode;
            }
         }
         return null;
      }

      @Override
      public Node<E> setCurrentTag(int tag)
      {
         this.tag = tag;
         return this;
      }

      @Override
      public int currentTag()
      {
         return tag;
      }

      @Override
      public int neighborTag(E a)
      {
         return getNeighbor(a).currentTag();
      }
      
   }
   
   
   
   @Override
   public Iterator<E> iterator()
   {
      
      return new Iterator<E>() {
         
         Iterator<GraphNode> itr = nodes.iterator();
         
         @Override
         public boolean hasNext()
         {
            return itr.hasNext();
         }

         @Override
         public E next()
         {
            return itr.next().item;
         }
         
      };
      
   }




   @Override
   public Node<E> getNode(E location)
   {
      // TODO Auto-generated method stub
      return null;
   }


}
