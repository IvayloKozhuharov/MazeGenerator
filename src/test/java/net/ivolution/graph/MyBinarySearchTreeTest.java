package net.ivolution.graph;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;

import org.junit.Test;
import org.junit.Assert;


public class MyBinarySearchTreeTest
{
   
   MyBinarySearchTree<Integer> tester = new MyBinarySearchTree<Integer>(true);
   Random RNGesus = new Random();
   ArrayList<Integer> values = new ArrayList<Integer>();
   class IntegerComp implements Comparator<Integer> {

      @Override
      public int compare(Integer o1, Integer o2)
      {
         return o1.compareTo(o2);
      }
         
   }
   
   public MyBinarySearchTreeTest()
   {
      for(int br = 0; br < 20; br++) {
         int temp = RNGesus.nextInt(100);
         if(tester.find(temp) == null) {
            values.add(temp);
            tester.add(temp);
         }
         else {
            br--;
         }
      }
      values.sort(new IntegerComp());
      System.out.println(tester + "\n");
      System.out.println(tester.toStringPreOrder() + "\n");
  }
   
//   @BeforeClass
//   void prep() {
//      for(int br = 0; br < 20; br++) {
//         values.get(br) = RNGesus.nextInt(100);
//         tester.add(values.get(br));
//      }
//   }
   
//   @Test
//   void testGetRandom()
//   {
//      
//      fail("Not yet implemented");
//   }
   
   
   @Test
   public void testGet()
   {
      for(int br = 0; br < 20; br++) {
         System.out.println("Value: " + values.get(br) + "\tValue found in BST: " + tester.get(br));
         Assert.assertEquals(values.get(br), tester.get(br));
      }
   }
   
   @Test
   public void testIterator() {
      Iterator<Integer> br = tester.iterator();
      int br0 = 0;
      while(br.hasNext()) {
         Integer temp = br.next();
         System.out.println("Value: " + values.get(br0) + "\tValue found in BST: " + temp);
         Assert.assertEquals(values.get(br0), temp);
         br0++;
      }
   }

}

// THIS IS A CHANGE