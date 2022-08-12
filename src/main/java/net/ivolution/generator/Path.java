package net.ivolution.generator;

class Path implements Comparable<Path>{
   public Integer a;
   public Integer b;
   
   public Path(Integer a, Integer b) {
      if(a > b) {
         this.a = b;
         this.b = a;
      }
      else {
         this.a = a;
         this.b = b;
      }
   }
   
   @Override
   public int compareTo(Path o)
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
