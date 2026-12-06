import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class MazeFilesReader {

    public enum NodeType{
        REGULAR,
        START,
        END
    }
    public static int countTxtLines(String fileName) {
        int count = 0;
        try {
            Scanner fileReader = new Scanner(new File(fileName));

            while (fileReader.hasNextLine()) {
                fileReader.nextLine();
                count++;
            }
            fileReader.close();

        } catch (FileNotFoundException ex) {
            System.out.println("ERROR - Unable to locate file: " + fileName);
        }
        return count;
    }
    
    public static Node[] readNodes(String fileName)
    {
        int count = countTxtLines(fileName);
        int index = 0;
        Node[] nodes = new Node[count];

        try
        {
            Scanner nodeReader = new Scanner(new File(fileName));
            while(nodeReader.hasNextLine()) {

                String line = nodeReader.nextLine();
                String[] tokens = line.split(",");

                if (tokens.length < 3 || tokens.length > 4) {
                    System.out.println("ERROR - broken Node file line!");
                    continue;
                }

                int id;
                int x;
                int y;

                try {
                    id = Integer.parseInt(tokens[0]);
                    x = Integer.parseInt(tokens[1]);
                    y = Integer.parseInt(tokens[2]);

                } catch (NumberFormatException ex) {
                    System.out.println("ERROR - invalid number in Node file line!");
                    continue;
                }

                NodeType type = NodeType.REGULAR;
                boolean validType = true;

                if (tokens.length == 4) {
                    String stType = tokens[3];
                    if (stType.equalsIgnoreCase("start")) {
                        type = NodeType.START;
                    } else if (stType.equalsIgnoreCase("end")) {
                        type = NodeType.END;
                    } else {
                        System.out.println("ERROR - Node Type not recognized!");
                        validType = false;
                    }
                }
                if (validType) {
                    nodes[index] = new Node(id, x, y, type);
                    index++;
                }
            }
            nodeReader.close();
        }
        catch(FileNotFoundException ex) {
            System.out.println("ERROR - Unable to locate file: " + fileName);
        }
        return nodes;
    }
    
    public static Arc[] readArcs(String fileName, Node [] nodes)
    {
        int count = countTxtLines(fileName);
        int index = 0;
        Arc[] arcs = new Arc[count];

        try {
            Scanner arcReader = new Scanner(new File(fileName));
            while (arcReader.hasNextLine()) {
                String line = arcReader.nextLine();
                String[] tokens = line.split(",");
                if (tokens.length < 3 || tokens.length > 4) {
                    System.out.println("ERROR - broken Arc file line!");
                    continue;
                }

                int firstNodeID = 0;
                int secondNodeID = 0;
                double arcLength = 0.0;
                try {

                    firstNodeID = Integer.parseInt(tokens[0]);
                    secondNodeID = Integer.parseInt(tokens[1]);
                    arcLength = Double.parseDouble(tokens[2]);

                } catch (NumberFormatException exp) {
                    System.out.println("ERROR - invalid number in the Arc file line!");
                    continue;
                }

                Node firstNode = null;
                Node secondNode = null;

                for (int i = 0; i < nodes.length; i++) {
                    if (nodes[i] != null) {
                        if (firstNodeID == nodes[i].getId()) {
                            firstNode = nodes[i];
                        } else if (secondNodeID == nodes[i].getId()) {
                            secondNode = nodes[i];
                        }
                    }
                }
                if (firstNode != null && secondNode != null) {
                    arcs[index] = new Arc(firstNode, secondNode, arcLength);
                    index++;
                }
            }
            arcReader.close();
        } catch(FileNotFoundException ex) {
            System.out.println("ERROR - Unable to locate file: " + fileName);
        }
        return arcs;
    }
}