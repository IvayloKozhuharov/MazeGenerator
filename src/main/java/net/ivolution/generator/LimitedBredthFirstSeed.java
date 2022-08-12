package net.ivolution.generator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.Random;

import net.ivolution.graph.MyBinarySearchTree;
import net.ivolution.graph.MyGraph;
import net.ivolution.graph.Node;

public class LimitedBredthFirstSeed implements Seed{
   
   private static int IDcount = 1;
   public int ID;
   public int spreadLimit;
   public Deque<Node<Integer>> currentHeads;
   public Deque<Node<Integer>> backlog;
   public MyBinarySearchTree<Integer> seedDomain;
   public MyGraph<Integer> mazeRef;
   public MyBinarySearchTree<Path> corridors;
   public ArrayList<BridgePath> borderPaths;
   
   public LimitedBredthFirstSeed(int spreadLimit, Integer start, MyGraph<Integer> mazeframe, MyBinarySearchTree<Path> corridors) {
      ID = IDcount;
      IDcount++;
      this.spreadLimit = spreadLimit;
      currentHeads = new ArrayDeque<Node<Integer>>();
      mazeRef = mazeframe;
//      System.out.println("Mazeframe index: " + start + ", value: " + mazeRef.getNode(start));
      currentHeads.add(mazeRef.getNode(start));
      currentHeads.peek().setCurrentTag(ID);
      backlog = new ArrayDeque<Node<Integer>>();
      seedDomain = new MyBinarySearchTree<Integer>();
      borderPaths = new ArrayList<BridgePath>();
      this.corridors = corridors;
   }
   
   @Override
   public boolean step(Random RNGesus) {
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
               addToBorders(currentHead.getItem(), currentHead.currentTag(), neighbor.getItem(), neighbor.currentTag(), RNGesus);
            }
         }
      }
      
      if((currentHeads.size() < spreadLimit-2 || currentHeads.isEmpty()) && !backlog.isEmpty()) {
//         System.out.println("\n" + "Current overflow of ID " + ID + " is:" + backlog.size());
         while(!backlog.isEmpty()) {
            Node<Integer> temp = backlog.poll();
            if(temp.currentTag() == (-ID)) {
               connectToSeed(temp);
               break;
            }
         }
      }
      
      return true;
   }
   
   private void connectToSeed(Node<Integer> node) {
      
      currentHeads.add(node);
      node.setCurrentTag(ID);
      Iterator<Node<Integer>> backlogNeighbor = new RandomUniquePull<Node<Integer>>(node.getNeighbors());
      while(backlogNeighbor.hasNext()) {
         Node<Integer> connection = backlogNeighbor.next();
         if(connection.currentTag() == ID) {
            corridors.add(new Path(node.getItem(), connection.getItem()));
            break;
         }
      }

      
   }
   
   private void addToBorders(Integer a, Integer aID, Integer b, Integer bID, Random RNGesus) {
//      BridgePath temp = new BridgePath(a, Math.abs(aID), b, Math.abs(bID));
//      Comparator bridgeComp = new Comparator<BridgePath>()
//      {
//
//         @Override
//         public int compare(BridgePath o1, BridgePath o2)
//         {
//            return o1.compareTo(o2);
//         }
//         
//      };
//      int indexOfBorders = borderPaths.indexOf(temp);
//      if(indexOfBorders == -1) {
//         borderPaths.add(temp);
//         borderPaths.sort(bridgeComp);
//         return;
//      }
//      else {
//         int rand = RNGesus.nextInt(2);
//         if(rand < 1) {
//            borderPaths.set(indexOfBorders, temp);
//            borderPaths.sort(bridgeComp);
//         }
//         return;
//      }
      borderPaths.add(new BridgePath(a, Math.abs(aID), b, Math.abs(bID)));
   }
   
   private boolean addToCurrentHeads(Node<Integer> currentHead, Node<Integer> newHead) {
      if(currentHeads.size() >= spreadLimit) {
         newHead.setCurrentTag((-ID));
         backlog.add(newHead);
         return false;
      }
      newHead.setCurrentTag(ID);
      corridors.add(new Path(currentHead.getItem(), newHead.getItem()));
      return currentHeads.add(newHead);
   }

   @Override
   public ArrayList<BridgePath> getBorderPaths()
   {
      return borderPaths;
   }
   
   
   
}