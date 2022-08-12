package net.ivolution.generator;

public class Timer
{
   public static long start = System.currentTimeMillis();
   
   public static void print(String input) {
      long temp = System.currentTimeMillis();
      System.out.println(input + " " + (temp - start) + " ms");
      start = temp;
   }
   
}
