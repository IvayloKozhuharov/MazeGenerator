package net.ivolution.generator;

import net.ivolution.graph.Node;

class Path<T extends Comparable<T>> implements Comparable<Path<T>>{
   public Node<T> a;
   public Node<T> b;
   
   public Path(Node<T> a, Node<T> b) {
      if(a.compareTo(b) < 0) {
         this.a = b;
         this.b = a;
      }
      else {
         this.a = a;
         this.b = b;
      }
   }
   
   @Override
   public int compareTo(Path<T> o)
   {
      int comp = a.compareTo(o.a);
      if(comp == 0) {
         return b.compareTo(o.b);
      }
      return comp;
   }
   
   @Override
   public String toString() {
      return "(" + a + ", " + b + ")";
   }
   
}
