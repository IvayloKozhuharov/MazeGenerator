package net.ivolution.generator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import net.ivolution.graph.MyBinarySearchTree;
import net.ivolution.graph.MyGraph;
import net.ivolution.graph.Node;

public class HTMLQuadMazeDisplayer
{
   
   private int width, height;
   private MyGraph<Integer> mazeframe;
   private MyBinarySearchTree<Path> corridors;
   
   public HTMLQuadMazeDisplayer(int width, int height, MyGraph<Integer> mazeframe, MyBinarySearchTree<Path> corridors) {
      this.width = width;
      this.height = height;
      this.mazeframe = mazeframe;
      this.corridors = corridors;
   }
   
   public void setWidth(int nWidth) {
      width = nWidth;
   }
   
   public void setHeight(int nHeight) {
      height = nHeight;
   }
   
   public void HTMLMazeGenerator() {
      
      try
      {
         File htmlMazeOut = new File("maze.html");
         htmlMazeOut.delete();
         htmlMazeOut.createNewFile();
         FileWriter writer = new FileWriter(htmlMazeOut);
         writer.append("<!DOCTYPE html>\n<html>\n\n<head>\n<title>" + width + " by " + height + " maze</title>\n</head>\n\n<body>\n");
//         writer.append("table {\n\tborder: 1px solid black;\n}\n");
//         writer.append("table, td {\n\tborder-collapse: collapse;\n}\n");
         
         writer.append("<table style=\"border: 4px solid black; border-collapse: collapse;\">\n\n");
         
         for(int br = 0; br < height; br++) {
            
            writer.append("<tr>\n");
            StringBuilder wallDirections = new StringBuilder();
            
            for(int br0 = (br*width) + 1; br0 <= ((br+1) * width); br0++) {
               
               writer.append("\t<td style=\"text-align: center; border-collapse: collapse; ");
               
               boolean[] walls = position(br0, width, height);
               wallDirections.append("[");
               if(walls[0]) {
                  if(corridors.find(new Path(br0, br0-width)) == null) {
                     writer.append("border-top: 4px solid black; ");
                     wallDirections.append("1, ");
                  }
                  else {
                     wallDirections.append("0, ");
                  }
               }
               else {
                  wallDirections.append("1, ");
               }
               if(walls[1]) {
                  if(corridors.find(new Path(br0, br0+1)) == null) {
                     writer.append("border-right: 4px solid black; ");
                     wallDirections.append("1, ");
                  }
                  else {
                     wallDirections.append("0, ");
                  }
               }
               else {
                  wallDirections.append("1, ");
               }
               if(walls[2]) {
                  if(corridors.find(new Path(br0, br0+width)) == null) {
                     writer.append("border-bottom: 4px solid black; ");
                     wallDirections.append("1, ");
                  }
                  else {
                     wallDirections.append("0, ");
                  }
               }
               else {
                  wallDirections.append("1, ");
               }
               if(walls[3]) {
                  if(corridors.find(new Path(br0, br0-1)) == null) {
                     writer.append("border-left: 4px solid black; ");
                     wallDirections.append("1]");
                  }
                  else {
                     wallDirections.append("0]");
                  }
               }
               else {
                  wallDirections.append("1]");
               }
               
               writer.append("\">" + "<div style=\"height: 20px; width: 20px;\" id=\"[" + (br+1) + "," + (br0-(br*width)) + "]\" data=\"" + wallDirections.toString() + "\">");
               Node<Integer> tempNode = mazeframe.getNode(br0);
               writer.append("" + tempNode.currentTag());
               
               writer.append("</div>" + "</td>\n");
               wallDirections.delete(0, wallDirections.length());
               
//               if(br0 < ((br+1) * width)) {
//                  if(corridors.find(new Path(br0, (br0+1))) != null) {
//                  }
//                  else {
//                  }
//               }
            }
            
            writer.append("</tr>\n");
            
         }
         
         writer.append("\n</table>\n");
         writeScript(writer);
         writer.append("</body>\n\n</html>");
//         Timer.print("\nTime to complete HTML writing: ");
         writer.close();
      } catch (IOException e)
      {
         e.printStackTrace();
      }
      
   }
   
   private void writeScript(FileWriter output) throws IOException {
      output.append("<script>\n");
      output.append("\tlet currpos = [1, 1];\n"
            + "\tlet currElement = document.getElementById(JSON.stringify(currpos));\n"
            + "\tlet counter = 5;\n");
      output.append("\tlet blink = function(state){\n"
            + "\t\tcurrElement.style.backgroundColor = state;\n"
            + "\t\tif(state === 'black' && counter > 1) state = 'white';\n"
            + "\t\telse state = 'black';\n"
            + "\t\tif(counter <= 5) counter = counter + 1\n"
            + "\t\tsetTimeout(blink, 250, state);\n"
            + "\t}\n");
      output.append("\tconsole.log(JSON.stringify(currpos));\n");
      output.append("\tblink('white');\n");
      output.append("\tdocument.addEventListener('keydown', function(event) {\n" +
            "\t\tlet currData = JSON.parse(currElement.getAttribute('data'));\n" +
            "\t\tif(event.keyCode === 37 && !currData[3]) {\n" + 
            "\t\t\tcurrpos[1] = currpos[1] - 1;\n" + 
            "\t\t\tcurrElement.style.backgroundColor = 'white';\n" + 
            "\t\t\tcurrElement = document.getElementById(JSON.stringify(currpos));\n" + 
            "\t\t\tcurrElement.style.backgroundColor = 'black';\n" + 
            "\t\t\tcounter = 0;\n" + 
            "\t\t}\n" +
            "\t\telse if(event.keyCode === 38 && !currData[0]) {\n" +
            "\t\t\tcurrpos[0] = currpos[0] - 1;\n" + 
            "\t\t\tcurrElement.style.backgroundColor = 'white';\n" + 
            "\t\t\tcurrElement = document.getElementById(JSON.stringify(currpos));\n" + 
            "\t\t\tcurrElement.style.backgroundColor = 'black';\n" + 
            "\t\t\tcounter = 0;\n" + 
            "\t\t}\n" +
            "\t\telse if(event.keyCode === 39 && !currData[1]) {\n" + 
            "\t\t\tcurrpos[1] = currpos[1] + 1;\n" + 
            "\t\t\tcurrElement.style.backgroundColor = 'white';\n" + 
            "\t\t\tcurrElement = document.getElementById(JSON.stringify(currpos));\n" + 
            "\t\t\tcurrElement.style.backgroundColor = 'black';\n" + 
            "\t\t\tcounter = 0;\n" + 
            "\t\t}\n" + 
            "\t\telse if(event.keyCode === 40 && !currData[2]) {\n" +
            "\t\t\tcurrpos[0] = currpos[0] + 1;\n" + 
            "\t\t\tcurrElement.style.backgroundColor = 'white';\n" + 
            "\t\t\tcurrElement = document.getElementById(JSON.stringify(currpos));\n" + 
            "\t\t\tcurrElement.style.backgroundColor = 'black';\n" + 
            "\t\t\tcounter = 0;\n" + 
            "\t\t}\n" +
            "\t});\n");
      output.append("</script>\n\n");
   }

   
   private boolean[] position(int num, int width, int height) {
      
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
   
   
}
