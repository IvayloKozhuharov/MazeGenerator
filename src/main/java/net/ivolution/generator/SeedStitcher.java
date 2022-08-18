package net.ivolution.generator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

import net.ivolution.graph.MyBinarySearchTree;

public class SeedStitcher
{
   
   private ArrayList<Seed<Integer>> seeds;
   private ArrayList<BridgePath<Integer>> candidates;
   private MyBinarySearchTree<Path<Integer>> corridors;
   private int numOfStitches;
   private Random RNGesus;
   
   public SeedStitcher(ArrayList<Seed<Integer>> seeds, MyBinarySearchTree<Path<Integer>> corridors, int numOfStitches) {
      this.seeds = seeds;
      this.corridors = corridors;
      candidates = new ArrayList<BridgePath<Integer>>();
      this.numOfStitches = numOfStitches;
      RNGesus = new Random();
   }
   
   public void stitch() {
      
      for(int br = 0; br < seeds.size(); br++) {
         pickCandidates(seeds.get(br));
      }
      
      if(candidates.isEmpty()) {
         return;
      }
      
      candidates.sort(new Comparator<BridgePath<Integer>>()
      {
         
         @Override
         public int compare(BridgePath<Integer> o1, BridgePath<Integer> o2)
         {
            return o1.compareTo(o2);
         }
      });
      
      int IDstart = 0;
//      System.out.println("\nBorders size: " + candidates.size());
      for(int br = 1; br < candidates.size(); br++) {
         if(!candidates.get(br).equals(candidates.get(br-1)) || !(br+1 < candidates.size())) {
            for(int br0 = 0; br0 < numOfStitches; br0++) {
               int temp = RNGesus.nextInt(br-IDstart);
//               System.out.println("\tIndex: " + (IDstart + temp) + "\tPointing at element: " + candidates.get(IDstart + temp));
               corridors.add(candidates.get(IDstart + temp).convertToPath());
            }
            IDstart = br;
         }
      }
      
   }
   
   private void pickCandidates(Seed<Integer> seed) {
      ArrayList<BridgePath<Integer>> borders = seed.getBorderPaths();
      if(borders.isEmpty()) {
         return;
      }
      
      borders.sort(new Comparator<BridgePath<Integer>>()
      {

         @Override
         public int compare(BridgePath<Integer> o1, BridgePath<Integer> o2)
         {
            return o1.compareTo(o2);
         }
      });
      
      int IDstart = 0;
//      System.out.println("\nBorders size: " + borders.size());
      for(int br = 1; br < borders.size(); br++) {
         if(!borders.get(br).equals(borders.get(br-1)) || !(br+1 < borders.size())) {
            for(int br0 = 0; br0 < numOfStitches; br0++) {
               int temp = RNGesus.nextInt(br-IDstart);
//               System.out.println("\tIndex: " + IDstart + temp + "\tPointing at element: " + borders.get(IDstart + temp));
               candidates.add(borders.get(IDstart + temp));
            }
            IDstart = br;
         }
      }
   }
   
}
