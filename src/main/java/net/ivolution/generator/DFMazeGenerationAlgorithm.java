package net.ivolution.generator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Random;

public class DFMazeGenerationAlgorithm
{
   
   static Random RNGesus = new Random();
   
//   public static void depthFirstSearch(Integer current,  MyGraph<Integer> mazeframe, MyBinarySearchTree<Path> corridors) {
//      mazeframe.hasNode(current);
//      if(mazeframe.currentTag() == 1) {
//         return;
//      }
//      mazeframe.setCurrentTag(1);
//      Iterator<Integer> unvisited = new RandomUniquePull<Integer>(mazeframe.getCurrentEdges());
//      while(unvisited.hasNext()) {
//         Integer neighbor = unvisited.next();
//         mazeframe.hasNode(neighbor);
//         if(mazeframe.currentTag() == 0) {
//            corridors.add(new Path(current, neighbor));
//            depthFirstSearch(mazeframe.getCurrent(), mazeframe, corridors);
//         }
//      }
//   }
   
   public static ArrayList<Seed<Integer>> multiBredthFirstSearch(int seedStitches, QuadMazeContainer gen) {
      
      Deque<Seed<Integer>> seeds = new ArrayDeque<Seed<Integer>>();
      ArrayList<Seed<Integer>> seedsOut = new ArrayList<Seed<Integer>>();
      
      for(int br = 0; br < ((gen.getTotal())/200 + 1); br++) {
         
         Integer temp = RNGesus.nextInt(gen.getTotal()) + 1;
         seeds.add(new LimitedBredthFirstSeed(5, gen.getMazeframe().getNode(temp), gen.getMazeframe(), gen.getCorridors()));
//         System.out.println("Seed at: " + ((temp/width) + 1) + "," + ((temp%width)));
         
      }
      
      while(!seeds.isEmpty()) {
         Seed<Integer> temp = seeds.poll();
         if(temp.step()) {
            seeds.add(temp);
         }
         else {
            seedsOut.add(temp);
         }
//         System.out.println("\n\n");
//         gen.printMaze();
      }
      
      SeedStitcher stitcher = new SeedStitcher(seedsOut, gen.getCorridors(), seedStitches);
      stitcher.stitch();
      
      return seedsOut;
      
   }
   
   public static void main(String[] args)
   {
      
      new Timer();
      
      int width = 25;
      int height = 25;
      
      QuadMazeContainer gen = new QuadMazeContainer(width, height);
      gen.generateMazeframe();
      
//      depthFirstSearch(1, mazeframe, corridors);
      multiBredthFirstSearch(1, gen);
      
      Timer.print("\nTime to generate maze: ");
      
      HTMLQuadMazeRenderer mazeHTML = new HTMLQuadMazeRenderer(gen);
      mazeHTML.HTMLMazeGenerator();
      
      Timer.print("\nTime to generate the HTML file: ");
      
//      gen.printMaze();
//      
//      Timer.print("\nTime to print the maze in the console: ");
   }
   
}
