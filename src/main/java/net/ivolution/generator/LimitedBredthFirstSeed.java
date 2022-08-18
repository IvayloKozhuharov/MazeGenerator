package net.ivolution.generator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;

import net.ivolution.graph.MyBinarySearchTree;
import net.ivolution.graph.MyGraph;
import net.ivolution.graph.Node;

public class LimitedBredthFirstSeed implements Seed<Integer>{
   
   private static int IDcount = 1;
   public int ID;
   public int spreadLimit;
   public Deque<Node<Integer>> currentHeads;
   public Deque<Node<Integer>> backlog;
   public MyBinarySearchTree<Integer> seedDomain;
   public MyGraph<Integer> mazeRef;
   public MyBinarySearchTree<Path<Integer>> corridors;
   public ArrayList<BridgePath<Integer>> borderPaths;
   
   public LimitedBredthFirstSeed(int spreadLimit, Node<Integer> start, MyGraph<Integer> mazeframe, MyBinarySearchTree<Path<Integer>> corridors) {
      ID = IDcount;
      IDcount++;
      this.spreadLimit = spreadLimit;
      currentHeads = new ArrayDeque<Node<Integer>>();
      mazeRef = mazeframe;
//      System.out.println("Mazeframe index: " + start + ", value: " + mazeRef.getNode(start));
      currentHeads.add(start);
      currentHeads.peek().setCurrentTag(ID);
      backlog = new ArrayDeque<Node<Integer>>();
      seedDomain = new MyBinarySearchTree<Integer>();
      borderPaths = new ArrayList<BridgePath<Integer>>();
      this.corridors = corridors;
   }
   
   @Override
   public boolean step() {
      if(currentHeads.isEmpty() && backlog.isEmpty()) {
         return false;
      }
      
      if(!currentHeads.isEmpty()) {
         Node<Integer> currentHead = currentHeads.poll();
         Iterator<Node<Integer>> headNeighbors = new RandomUniquePull<Node<Integer>>(currentHead.getNeighbors());
         while(headNeighbors.hasNext()) {
            Node<Integer> neighbor = headNeighbors.next();
            int currentState = neighbor.currentTag();
            if(currentState == 0 || currentState == (-ID)) {
               addToCurrentHeads(currentHead, neighbor);
            }
            else if(currentState != ID){
               addToBorders(currentHead, neighbor);
            }
         }
      }
      
//      if((currentHeads.size() < spreadLimit-2 || currentHeads.isEmpty()) && !backlog.isEmpty()) {
//         System.out.println("\n" + "Current overflow of ID " + ID + " is:" + backlog.size());
      while((currentHeads.size() < spreadLimit-2 || currentHeads.isEmpty()) && !backlog.isEmpty()) {
         Node<Integer> temp = backlog.poll();
         if(temp.currentTag() == (-ID)) {
            connectToSeed(temp);
            break;
         }
      }
//      }
      
      return true;
   }
   
   private void connectToSeed(Node<Integer> node) {
      
      currentHeads.add(node);
      node.setCurrentTag(ID);
      Iterator<Node<Integer>> backlogNeighbor = new RandomUniquePull<Node<Integer>>(node.getNeighbors());
      while(backlogNeighbor.hasNext()) {
         Node<Integer> connection = backlogNeighbor.next();
         if(connection.currentTag() == ID) {
            corridors.add(new Path<Integer>(node, connection));
            break;
         }
      }

      
   }
   
   private void addToBorders(Node<Integer> a, Node<Integer> b) {
      borderPaths.add(new BridgePath<Integer>(a, b));
   }
   
   private boolean addToCurrentHeads(Node<Integer> currentHead, Node<Integer> newHead) {
      if(currentHeads.size() >= spreadLimit) {
         newHead.setCurrentTag((-ID));
         backlog.add(newHead);
         return false;
      }
      newHead.setCurrentTag(ID);
      corridors.add(new Path<Integer>(currentHead, newHead));
      return currentHeads.add(newHead);
   }

   @Override
   public ArrayList<BridgePath<Integer>> getBorderPaths()
   {
      return borderPaths;
   }
   
   
   
}