package net.ivolution.generator;

class BridgePath implements Comparable<BridgePath>{
   public int ID;
   public Integer a;
   public Integer b;
   
   public BridgePath(Integer a, Integer aID, Integer b, Integer bID) {
      if(aID > bID) {
         ID = bID*10000 + aID;
         this.a = b;
         this.b = a;
      }
      else {
         ID = aID*10000 + bID;
         this.a = a;
         this.b = b;
      }
   }
   
   @Override
   public int compareTo(BridgePath o)
   {
      return Integer.compare(ID, o.ID);
   }
   
   @Override
   public String toString() {
      return "(" + a + ", " + b + "):" + ID;
   }
   
   public Path convertToPath() {
      return new Path(a, b);
   }
   
   @Override
   public boolean equals(Object o) {
      if(!(o instanceof BridgePath)) {
         return false;
      }
      return ((BridgePath) o).ID == this.ID;
   }
   
}
