package net.ivolution.generator;

import java.util.ArrayList;

public interface Seed<E extends Comparable<E>>
{
   
   public boolean step();
   
   public ArrayList<BridgePath<E>> getBorderPaths();
   
}
