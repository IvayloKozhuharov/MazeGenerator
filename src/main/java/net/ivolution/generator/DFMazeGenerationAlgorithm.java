package net.ivolution.generator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import net.ivolution.graph.MyBinarySearchTree;
import net.ivolution.graph.MyGraph;
import net.ivolution.graph.Node;
//import sun.security.util.Length;

public class DFMazeGenerationAlgorithm
{
   
   static Random RNGesus = new Random();
   static final char BLOCK = '+';
   
   public static boolean[] position(int num, int width, int height) {
      
      boolean[] connections = {true, true, true, true};
      
      if(num <= width) {
         connections[0] = false;
      }
      
      if(num % width == 1) {
         connections[3] = false;
      }
      
      if(num % width == 0) {
         connections[1] = false;
      }
      
      if(num > ((height - 1) * width)) {
         connections[2] = false;
      }
      
      return connections;
      
   }
   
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
   
   public static ArrayList<Seed> multiBredthFirstSearch(int width, int height, MyGraph<Integer> mazeframe, MyBinarySearchTree<Path> corridors, int seedStitches) {
      
      Deque<Seed> seeds = new ArrayDeque<Seed>();
      ArrayList<Seed> seedsOut = new ArrayList<Seed>();
      
      for(int br = 0; br < ((width*height)/100 + 1); br++) {
         
         Integer temp = RNGesus.nextInt(width*height) + 1;
         seeds.add(new LimitedBredthFirstSeed(5, temp, mazeframe, corridors));
//         System.out.println("Seed at: " + ((temp/width) + 1) + "," + ((temp%width)));
         
      }
      
      while(!seeds.isEmpty()) {
         Seed temp = seeds.poll();
         if(temp.step(RNGesus)) {
            seeds.add(temp);
//            System.out.println("True");
         }
         else {
            seedsOut.add(temp);
//            System.out.println("False");
         }
//         System.out.println("\n");
//         printMaze(width, height, corridors, mazeframe);
      }
      
//      for(int br = 0; br < seedsOut.size(); br++) {
//         Seed temp = seedsOut.get(br);
////         System.out.println(temp.borderPaths);
//         Iterator<BridgePath> itr = temp.getBorderPaths().iterator();
//         while(itr.hasNext()) {
//            corridors.add(itr.next().convertToPath());
//         }
//      }
      
      SeedStitcher stitcher = new SeedStitcher(seedsOut, corridors, seedStitches);
      stitcher.stitch();
      
      return seedsOut;
      
   }
   
   public static void printMaze(int width, int height, MyBinarySearchTree<Path> corridors, MyGraph<Integer> mazeframe) {
      
      for(int br = 0; br < height; br++) {
         for(int br0 = (br*width) + 1; br0 <= ((br+1) * width); br0++) {
            Node<Integer> tempNode = mazeframe.getNode(br0);
            System.out.print(tempNode.currentTag());
            if(br0 < ((br+1) * width)) {
               if(corridors.find(new Path(br0, (br0+1))) != null) {
                  System.out.print(BLOCK);
               }
               else {
                  System.out.print(" ");
               }
            }
         }
         System.out.print("\n");
         if(br < height-1) {
            for(int br0 = (br*width) + 1; br0 <= ((br+1) * width); br0++) {
               if(corridors.find(new Path(br0, (br0+width))) != null) {
                  System.out.print(BLOCK);
               }
               else {
                  System.out.print(" ");
               }
               if(br0 < ((br+1) * width)) {
                  System.out.print(" ");
               }
            }
            System.out.print("\n");
         }
      }
      
   }
   
   
   public static void main(String[] args)
   {
      
      new Timer();
      
      int width = 25;
      int height = 25;
      
      int totalSize = width * height;
      
      MyGraph<Integer> mazeframe = new MyGraph<Integer>();
      
      for(int br = 1; br <= totalSize; br++) {
         mazeframe.addNode(br);
      }
      
      Timer.print("\nTime to add all nodes:");
      
      Iterator<Integer> itr = mazeframe.iterator();
      
      while(itr.hasNext()) {
         Integer current = itr.next();
         boolean[] edges = position(current, width, height);
         if(edges[0]) {
            mazeframe.addEdge(current, (current-width));
         }
         if(edges[1]) {
            mazeframe.addEdge(current, (current+1));
         }
         if(edges[2]) {
            mazeframe.addEdge(current, (current+width));
         }
         if(edges[3]) {
            mazeframe.addEdge(current, (current-1));
         }
      }
      
//      System.out.println(mazeframe);
      
      Timer.print("\nTime to make all of the connections: ");
      
      MyBinarySearchTree<Path> corridors = new MyBinarySearchTree<Path>(true);
      mazeframe.setAllTags(0);
      
      Timer.print("\nTime to set all Tags: ");
//      depthFirstSearch(1, mazeframe, corridors);
      ArrayList<Seed> seedsOut = multiBredthFirstSearch(width, height, mazeframe, corridors, 1);
      
      Timer.print("\nTime to generate maze: ");
      
//      System.out.println("\n" + corridors);
      
//      System.out.println("\n");
//      printMaze(width, height, corridors, mazeframe);
      
//      BridgePath bridge1 = new BridgePath(10, 3, 11, 5);
//      BridgePath bridge2 = new BridgePath(5, 3, 6, 5);
      
//      System.out.println(bridge1.equals(bridge2));
//      System.out.println(bridge1);
//      System.out.println(bridge2);
      
      HTMLQuadMazeDisplayer mazeHTML = new HTMLQuadMazeDisplayer(width, height, mazeframe, corridors);
      mazeHTML.HTMLMazeGenerator();
      
      Timer.print("\nTime to generate the HTML file: ");
      
   }
   
}
