package net.ivolution.generator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class RandomUniquePull<E> implements Iterator<E>
{
   
   private ArrayList<E> holder;
   private Random RNGesus;
   
   public RandomUniquePull(ArrayList<E> input){
      
      holder = (ArrayList<E>) input.clone();
      RNGesus = new Random();
      
   }

   @Override
   public boolean hasNext()
   {
      return (!holder.isEmpty());
   }

   @Override
   public E next()
   {
      return holder.remove(RNGesus.nextInt(holder.size()));
   }
   
   
}
