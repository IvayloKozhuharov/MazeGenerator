package net.ivolution.graph;

public class ArrayListNode<E extends Comparable<E> & Node<T>, T extends Comparable<T>> extends MyArrayList<E>
{
   
   public ArrayListNode() {
      super();
   }
   
   public ArrayListNode(int capacity) {
      super(capacity);
   }
   
   public boolean containsByItem(T item) {
      return (indexOfItem(item) != -1);
   }
   
   public int indexOfItem(T item) {
      if(item == null) {
         throw new NullPointerException("The item given was a NULL!");
      }
      for(int br = 0; br < super.size(); br++) {
      comparisons++;
         if(0 == item.compareTo(list[br].getItem())) {
            return br;
         }
      }
      return -1;
   }
   
   
   
}
