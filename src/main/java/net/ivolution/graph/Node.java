package net.ivolution.graph;

import java.util.ArrayList;

public interface Node<E>
{
   
   public E getItem();
   
   public ArrayList<Node<E>> getNeighbors();
   
   public boolean hasEdge(E a);
   
   public Node<E> getNeighbor(E a);
   
   public Node<E> setCurrentTag(int tag);
   
   public int currentTag();

   public int neighborTag(E a);
   
}
