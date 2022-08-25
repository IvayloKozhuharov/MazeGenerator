package net.ivolution.generator;

import net.ivolution.graph.Node;

class BridgePath<T extends Comparable<T>> implements Comparable<BridgePath<T>>{
   public int ID;
   public Node<T> a;
   public Node<T> b;
   
   public BridgePath(Node<T> a, Node<T> b) {
      if(Math.abs(a.currentTag()) > Math.abs(b.currentTag())) {
         this.a = b;
         this.b = a;
      }
      else {
         this.a = a;
         this.b = b;
      }
      ID = Math.abs(this.a.currentTag())*10000 + Math.abs(this.b.currentTag());
   }
   
   @Override
   public int compareTo(BridgePath<T> o)
   {
      return Integer.compare(ID, o.ID);
   }
   
   @Override
   public String toString() {
      return "(" + a + ", " + b + "):" + ID;
   }
   
   public Path<T> toPath() {
      return new Path<T>(a, b);
   }
   
   @Override
   public boolean equals(Object o) {
      if(!(o instanceof BridgePath)) {
         return false;
      }
      return ((BridgePath<T>) o).ID == this.ID;
   }
   
}
