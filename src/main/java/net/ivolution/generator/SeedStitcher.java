package net.ivolution.generator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

import net.ivolution.graph.MyBinarySearchTree;

public class SeedStitcher
{
   
   private ArrayList<Seed> seeds;
   private ArrayList<BridgePath> candidates;
   private MyBinarySearchTree<Path> corridors;
   private int numOfStitches;
   private Random RNGesus;
   
   public SeedStitcher(ArrayList<Seed> seeds, MyBinarySearchTree<Path> corridors, int numOfStitches) {
      this.seeds = seeds;
      this.corridors = corridors;
      candidates = new ArrayList<BridgePath>();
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
      
      candidates.sort(new Comparator<BridgePath>()
      {
         
         @Override
         public int compare(BridgePath o1, BridgePath o2)
         {
            return o1.compareTo(o2);
         }
      });
      
      int IDstart = 0;
      System.out.println("\nBorders size: " + candidates.size());
      for(int br = 1; br < candidates.size(); br++) {
         if(!candidates.get(br).equals(candidates.get(br-1)) || !(br+1 < candidates.size())) {
            for(int br0 = 0; br0 < numOfStitches; br0++) {
               int temp = RNGesus.nextInt(br-IDstart);
               System.out.println("\tIndex: " + (IDstart + temp) + "\tPointing at element: " + candidates.get(IDstart + temp));
               corridors.add(candidates.get(IDstart + temp).convertToPath());
            }
            IDstart = br;
         }
      }
      
   }
   
   private void pickCandidates(Seed seed) {
      ArrayList<BridgePath> borders = seed.getBorderPaths();
      if(borders.isEmpty()) {
         return;
      }
      
      borders.sort(new Comparator<BridgePath>()
      {

         @Override
         public int compare(BridgePath o1, BridgePath o2)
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
