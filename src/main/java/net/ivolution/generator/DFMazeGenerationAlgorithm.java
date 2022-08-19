package net.ivolution.generator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Random;

import net.ivolution.graph.MyBinarySearchTree;
import net.ivolution.graph.MyGraph;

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
   
   public static ArrayList<Seed<Integer>> multiBredthFirstSearch(int width, int height, MyGraph<Integer> mazeframe, MyBinarySearchTree<Path<Integer>> corridors, int seedStitches, QuadMazeframeManager gen) {
      
      Deque<Seed<Integer>> seeds = new ArrayDeque<Seed<Integer>>();
      ArrayList<Seed<Integer>> seedsOut = new ArrayList<Seed<Integer>>();
      
      for(int br = 0; br < ((width*height)/200 + 1); br++) {
         
         Integer temp = RNGesus.nextInt(width*height) + 1;
         seeds.add(new LimitedBredthFirstSeed(5, mazeframe.getNode(temp), mazeframe, corridors));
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
      
      SeedStitcher stitcher = new SeedStitcher(seedsOut, corridors, seedStitches);
      stitcher.stitch();
      
      return seedsOut;
      
   }
   
   public static void main(String[] args)
   {
      
      new Timer();
      
      int width = 25;
      int height = 25;
      
      QuadMazeframeManager gen = new QuadMazeframeManager(width, height);
      
      MyGraph<Integer> mazeframe = gen.generateMazeframe();
      
      MyBinarySearchTree<Path<Integer>> corridors = gen.getCorridors();
      
//      depthFirstSearch(1, mazeframe, corridors);
      multiBredthFirstSearch(width, height, mazeframe, corridors, 1, gen);
      
      Timer.print("\nTime to generate maze: ");
      
      HTMLQuadMazeDisplayer mazeHTML = new HTMLQuadMazeDisplayer(width, height, gen);
      mazeHTML.HTMLMazeGenerator();
      
      Timer.print("\nTime to generate the HTML file: ");
      
//      gen.printMaze();
//      
//      Timer.print("\nTime to print the maze in the console: ");
   }
   
}
