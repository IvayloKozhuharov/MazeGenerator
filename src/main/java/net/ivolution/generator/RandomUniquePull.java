package net.ivolution.generator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class RandomUniquePull<E> implements Iterator<E>
{
   
   private E[] holder;
   private int floor;
   private Random RNGesus;
   
   public RandomUniquePull(ArrayList<E> input){
      
      holder = (E[]) input.toArray();
      floor = 0;
      RNGesus = new Random();
      
   }

   @Override
   public boolean hasNext()
   {
      return floor < holder.length;
   }

   @Override
   public E next()
   {
      int rand = RNGesus.nextInt(holder.length - floor);
      E temp = holder[floor + rand];
      holder[floor + rand] = holder[floor];
      holder[floor] = temp;
      floor++;
      return temp;
   }
   
   
}
