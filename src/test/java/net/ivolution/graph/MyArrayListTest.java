package net.ivolution.graph;

//import static org.junit.jupiter.api.Assertions.*;

import org.junit.Assert;
import org.junit.Test;

public class MyArrayListTest
{
   
   
   @Test
   public void testMyArrayList() {
      MyArrayList<Integer> test = new MyArrayList<Integer>(4);
      Assert.assertEquals(4, test.checkCapacity());
   }
   
   @Test
   public void testInsert() {
      MyArrayList<Integer> test = new MyArrayList<Integer>(2);
      
      test.insert(1, 0);
      Assert.assertEquals(1, test.size());
      Assert.assertEquals(2, test.checkCapacity());
      Assert.assertEquals((Integer) 1, test.get(0));
      test.insert(2, 0);
      Assert.assertEquals(2, test.size());
      Assert.assertEquals(2, test.checkCapacity());
      Assert.assertEquals((Integer) 2, test.get(0));
      Assert.assertEquals((Integer) 1, test.get(1));
      test.insert(3, 2);
      Assert.assertEquals(3, test.size());
      Assert.assertEquals(4, test.checkCapacity());
      Assert.assertEquals((Integer) 2, test.get(0));
      Assert.assertEquals((Integer) 1, test.get(1));
      Assert.assertEquals((Integer) 3, test.get(2));
      
   }
   
   @Test
   public void testInsert_Error() {
      MyArrayList<Integer> test = new MyArrayList<Integer>(2);
      Throwable err = null;
      try {
         test.insert(1, 1);
      } catch(Throwable e) {
         err = e;
      }
      Assert.assertTrue(err instanceof IndexOutOfBoundsException);
      err = null;
      try {
         test.insert(1, -1);
      } catch(Throwable e) {
         err = e;
      }
      Assert.assertTrue(err instanceof IndexOutOfBoundsException);
      
   }
   
   @Test
   public void testGet_Error() {
      MyArrayList<Integer> test = new MyArrayList<Integer>(2);
      Throwable err = null;
      try {
         test.get(0);
      } catch(Throwable e) {
         err = e;
      }
      Assert.assertTrue(err instanceof IndexOutOfBoundsException);
      err = null;
      try {
         test.get(-1);
      } catch(Throwable e) {
         err = e;
      }
      Assert.assertTrue(err instanceof IndexOutOfBoundsException);
   }
   

}
