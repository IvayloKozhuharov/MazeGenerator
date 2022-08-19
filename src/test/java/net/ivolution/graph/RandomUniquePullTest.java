package net.ivolution.graph;

import static org.junit.Assert.assertFalse;

import java.util.ArrayList;

import org.junit.Test;

import net.ivolution.generator.RandomUniquePull;

public class RandomUniquePullTest
{

   @Test
   public void testNext()
   {
      ArrayList<Integer> arr = new ArrayList<Integer>();
      arr.add(43);
      arr.add(12);
      arr.add(52);
      arr.add(8);
      arr.add(89);
      arr.add(75);
      arr.add(23);
      arr.add(56);
      RandomUniquePull<Integer> test = new RandomUniquePull<Integer>(arr);
      ArrayList<Integer> output = new ArrayList<Integer>();
      
      while(test.hasNext()) {
         Integer temp = test.next();
         System.out.println(temp);
         assertFalse(output.contains(temp));
         output.add(temp);
         System.out.println(temp);
      }
   }

}
