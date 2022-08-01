package net.ivolution.graph;

// Author: Ivaylo Kozhuharov

import java.util.ArrayList;
import java.util.Iterator;

public class MyGraph <E extends Comparable<E>> implements Iterable<E>, NavigableGraph<E>
{
   
   private MyBinarySearchTree<Node> nodes;
   private Node current;
//   private MyBinarySearchTree<Edge> edges;
   
   public MyGraph() {
      nodes = new MyBinarySearchTree<Node>(true);
      current = null;
//      edges = new MyBinarySearchTree<Edge>(true);
   }
   
   
   
   
   //NODE METHODS
   public boolean addNode(E node) {
      
      if(node == null) {
         return false;
      }
      
      if(nodes.find(new Node(node)) != null) {
         return false;
      }
      
      if(nodes.isEmpty()) {
         current = new Node(node);
         nodes.add(current);
         return true;
      }
      
      nodes.add(new Node(node));
      return true;
      
   }
   
   public E hasNode(E node) {
      if(node == null) {
         return null;
      }
      if(nodes.find(new Node(node)) == null) {
         return null;
      }
      current = nodes.find(new Node(node));
      return current.item;
   }
   
   public E removeNode(E node) {
      if(node == null) {
         return null;
      }
      
      Node tempNode = nodes.find(new Node(node));
      
      if(tempNode == null) {
         return null;
      }
      
      for(int br = 0; br < tempNode.neighbors.size(); br++) {
         tempNode.neighbors.get(br).neighbors.remove(tempNode.neighbors.get(br).neighbors.indexOf(tempNode));
      }
      
      nodes.remove(tempNode);
      
      if(current.compareTo(tempNode) == 0) {
         if(nodes.isEmpty()) {
            current = null;
         }
         else if(tempNode.neighbors.isEmpty()) {
            current = nodes.getRoot();
         }
         else{
            current = tempNode.neighbors.get(0);
         }
      }
      
      return tempNode.item;
      
   }
   
   
   
   
   //EDGE METHODS
   public boolean addEdge(E a, E b) {
      if(a == null || b == null) {
         return false;
      }
      
      Node tempA = nodes.find(new Node(a));
      Node tempB = nodes.find(new Node(b));
      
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
      
      Node tempA = nodes.find(new Node(a));
      Node tempB = nodes.find(new Node(b));
      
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
      
      Node tempA = nodes.find(new Node(a));
      Node tempB = nodes.find(new Node(b));
      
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
   
   
   
   
   //POINTER TO CURRENT METHODS
   public E getCurrent() {
      if(current == null) {
         return null;
      }
      return current.item;
   }
   
   public ArrayList<E> getCurrentEdges() {
      if(current == null) {
         return new ArrayList<E>();
      }
      ArrayList<E> edges = new ArrayList<E>();
      
      for(int br = 0; br < current.neighbors.size(); br++) {
         edges.add(current.neighbors.get(br).item);
      }
      
      return edges;
   }
   
   public boolean hasEdgeCurrent(E a) {
      if(a == null || current == null) {
         return false;
      }
      
      return current.neighbors.contains(new Node(a));
   }
   
   public E moveCurrentToNeighbor(E a) {
      if(a == null || current == null) {
         return null;
      }
      
      int index = current.neighbors.indexOf(new Node(a));
      
      if(index >= 0) {
         current = current.neighbors.get(index);
         return current.item;
      }
      
      return null;
      
   }
   
//   public boolean isCurrentNeighborVisited(E a) {
//      if(a == null || current == null) {
//         return false;
//      }
//      
//      return current.neighbors.get(current.neighbors.indexOf(new Node(a))).visited;
//   }
   
   //CURRENT VISITED METHODS (Methods that deal with whether the current node and its neighbors have been visited)
   public void setCurrentTag(int tag) {
      if(current == null) {
         return;
      }
      current.tag = tag;
   }
   
   public int currentTag() {
      if(current == null) {
         return 0;
      }
      return current.tag;
   }
   
   public int neighborTag(E a) {
      if(a == null || current == null) {
         return 0;
      }
      
      int index = current.neighbors.indexOf(new Node(a));
      if(index >= 0) {
         return current.neighbors.get(index).tag;
      }
      
      return 0;
      
   }
   
   public void setAllTags(int tag) {
      Iterator<Node> itr = nodes.iterator();
      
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
   class Node implements Comparable<Node>{
      
      public E item;
      public MyArrayList<Node> neighbors;
      public int tag;
      
      public Node(E item)
      {
         this.item = item;
         neighbors = new MyArrayList<Node>();
         tag = 0;
      }
      
      @Override
      public int compareTo(Node o)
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
      
   }
   
   
   
   @Override
   public Iterator<E> iterator()
   {
      
      return new Iterator<E>() {
         
         Iterator<Node> itr = nodes.iterator();
         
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
   public GraphPointer<E> getPointer(E location)
   {
      return new Pointer(nodes.find(new Node(location)));
   }
   
   class Pointer implements GraphPointer<E> {
      private Node current;
      
      public Pointer(Node location) {
         current = location;
      }
      
      @Override
      public E getCurrent()
      {
         if(current == null) {
            return null;
         }
         return current.item;
      }

      @Override
      public ArrayList<GraphPointer<E>> getCurrentEdges()
      {
         if(current == null) {
            return new ArrayList<GraphPointer<E>>();
         }
         ArrayList<GraphPointer<E>> edges = new ArrayList<GraphPointer<E>>();
         
         for(int br = 0; br < current.neighbors.size(); br++) {
            edges.add(new Pointer(current.neighbors.get(br)));
         }
         
         return edges;
      }

      @Override
      public boolean hasEdge(E a)
      {
         if(a == null || current == null) {
            return false;
         }
         
         return current.neighbors.contains(new Node(a));
      }

      @Override
      public E moveToNeighbor(E a)
      {
         if(a == null || current == null) {
            return null;
         }
         
         int index = current.neighbors.indexOf(new Node(a));
         
         if(index >= 0) {
            current = current.neighbors.get(index);
            return current.item;
         }
         
         return null;
      }

      @Override
      public GraphPointer<E> getPointerToNeighbor(E a)
      {
         if(a == null || current == null || !current.neighbors.contains(new Node(a))) {
            return null;
         }
         return new Pointer(current.neighbors.get(current.neighbors.indexOf(new Node(a))));
      }
      
      @Override
      public void setCurrentTag(int tag)
      {
         if(current == null) {
            return;
         }
         current.tag = tag;

      }

      @Override
      public int currentTag()
      {
         if(current == null) {
            return 0;
         }
         return current.tag;
      }
      
      @Override
      public int neighborTag(E a) {
         if(a == null || current == null) {
            return 0;
         }
         
         int index = current.neighbors.indexOf(new Node(a));
         if(index >= 0) {
            return current.neighbors.get(index).tag;
         }
         
         return 0;
         
      }

   }
   
}
