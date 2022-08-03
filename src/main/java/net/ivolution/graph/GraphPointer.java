package net.ivolution.graph;

import java.util.ArrayList;

public interface GraphPointer<E>
{
   
   public E getCurrent();
   
   public ArrayList<GraphPointer<E>> getCurrentEdges();
   
   public boolean hasEdge(E a);
   
   public E moveToNeighbor(E a);
   
   public GraphPointer<E> getPointerToNeighbor(E a);
   
   public void setCurrentTag(int tag);
   
   public int currentTag();

   public int neighborTag(E a);
   
}
