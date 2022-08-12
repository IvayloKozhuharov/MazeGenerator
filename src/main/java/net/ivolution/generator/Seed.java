package net.ivolution.generator;

import java.util.ArrayList;
import java.util.Random;

public interface Seed
{
   
   public boolean step(Random RNGesus);
   
   public ArrayList<BridgePath> getBorderPaths();
   
}
