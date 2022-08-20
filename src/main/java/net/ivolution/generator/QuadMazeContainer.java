package net.ivolution.generator;

import java.util.Iterator;
import java.util.Random;

import net.ivolution.graph.MyBinarySearchTree;
import net.ivolution.graph.MyGraph;
import net.ivolution.graph.Node;

public class QuadMazeContainer
{
   
   private static final char BLOCK = '+';
   private int width;
   private int height;
   private int totalSize;
   private MyGraph<Integer> mazeframe;
   private MyBinarySearchTree<Path<Integer>> corridors;

   
   public QuadMazeContainer(int width, int height) {
      this.width = width;
      this.height = height;
      totalSize = width * height;
      mazeframe = new MyGraph<Integer>();
      corridors = new MyBinarySearchTree<Path<Integer>>(true);
   }
   
   public MyGraph<Integer> generateMazeframe() {
      
      for(int br = 1; br <= totalSize; br++) {
         mazeframe.addNode(br);
      }
      
      Timer.print("\nTime to add all nodes:");
      
      Iterator<Integer> itr = mazeframe.iterator();
      
      while(itr.hasNext()) {
         Integer current = itr.next();
         boolean[] edges = position(current);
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
      
      return mazeframe;
   }
   
   public MyGraph<Integer> getMazeframe() {
      return mazeframe;
   }
   
   public MyBinarySearchTree<Path<Integer>> getCorridors(){
      return corridors;
   }
   
   public boolean[] position(int num) {
      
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
   
   public void printMaze() {
      
      for(int br = 0; br < height; br++) {
         for(int br0 = (br*width) + 1; br0 <= ((br+1) * width); br0++) {
            Node<Integer> tempNode = mazeframe.getNode(br0);
            System.out.print(tempNode.currentTag());
            if(br0 < ((br+1) * width)) {
               if(corridors.find(new Path<Integer>(mazeframe.getNode(br0), mazeframe.getNode(br0+1))) != null) {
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
               if(corridors.find(new Path<Integer>(mazeframe.getNode(br0), mazeframe.getNode(br0+width))) != null) {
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

   public int getWidth()
   {
      return width;
   }

   public int getHeight()
   {
      return height;
   }
   
   public int getTotal() {
      return width*height;
   }
   
}
