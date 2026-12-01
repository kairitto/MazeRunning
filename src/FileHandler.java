import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

// JS: These routines are individually quite good. 
// However, I am a little at a loss as to what exactly the class is. 
// What does it represent?  Not clear.  One clue to this is the vague name
// ("file handler" could mean almost anything). Another clue is that all three
// of the routines could just as easily be made static (try it: just put the word
// "static" in front of each. No change!)
public class FileHandler{
    public int countTxtLines(String fileName) {
        int count = 0;
        try {
            Scanner fileReader = new Scanner(new File(fileName));

            while (fileReader.hasNextLine()) {
                fileReader.nextLine();
                count++;
            }

            return count;

        } catch (FileNotFoundException ex) {
            System.out.println("ERROR - Unable to locate file: " + fileName);
        }
        return 0;
    }

    public Node[] readNodes(String fileName) {
// JS: Very good to use the line count in this way!
        int count = countTxtLines(fileName);
        int index = 0;
        Node[] nodes = new Node[count];

        try {
            Scanner nodeReader = new Scanner(new File(fileName));
            while (nodeReader.hasNextLine()) {
                String line = nodeReader.nextLine();
                String[] tokens = line.split(",");
                String type;
                int id = Integer.parseInt(tokens[0]);
                int x = Integer.parseInt(tokens[1]);
                int y = Integer.parseInt(tokens[2]);

// JS: The logic here is good, but I recommend an enum type to implement it. 
// This is cleaner and clearer in the code and avoids issues with capitalization, etc.
// (It is never a good idea to use data directly from a file or other input source
// for structural purposes.  (There are some well known security exploits, such as 
// SQL injection, that are based on this mistake. Security is not at issue here, but
// the principle is the same.) For enum types please see: https://docs.oracle.com/javase/tutorial/java/javaOO/enum.html
                if (tokens.length == 4) {
                    type = tokens[3];
                } else {
                    type = "Regular";
                }

                nodes[index] = new Node(id, x, y, type);
                index++;
            }
// JS: For the sake of good habits, you would want to include a nodeReader.close() 
// call at this point. Same comment in your other functions that use a Scanner. 
        } catch (FileNotFoundException ex) {
            System.out.println("ERROR - Unable to locate file: " + fileName);
        }
        return nodes;
    }
    
    public Arc[] readArcs(String fileName){
                int count = countTxtLines(fileName);
                int index = 0;
                Arc[] arcs = new Arc[count];
        try {
             Scanner arcReader = new Scanner(new File(fileName));
             while (arcReader.hasNextLine()) {
                String line = arcReader.nextLine();
                String[] tokens = line.split(",");
// JS: You are assuming here that the line has three tokens.
// Can't trust input!  Either check for tokens.length >= 3,
// or else catch an array index out of bounds exception.  
                int firstNode = Integer.parseInt(tokens[0]);
                int secondNode = Integer.parseInt(tokens[1]);
                double arcLength = Double.parseDouble(tokens[2]);

                arcs[index] = new Arc(firstNode,secondNode, arcLength);
                index++;

             }
        } catch (FileNotFoundException ex) {
                System.out.println("ERROR - Unable to locate file: " +fileName);
        } return arcs;
    }
}