import javax.swing.JFrame;
import javax.swing.SwingUtilities;
public static void main(String [] args) {

// JS: This first bit, about reading in the data, absolutely should also have been encapsulated
// in the MazeFilesReader class, along with the readNodes and readArcs methods.  
// You don't want to clutter up the main() function with this sort of detail.      
    Scanner scanner = new Scanner(System.in);
    System.out.println("Please enter the file name for Nodes: ");
    String fileNameNodes = scanner.nextLine();
    System.out.println("Please enter the file name for Arcs: ");
    String fileNameArcs = scanner.nextLine();

    MazeFilesReader fileHans = new MazeFilesReader();
    Node[] nodes = fileHans.readNodes(fileNameNodes);
    Arc[] arcs = fileHans.readArcs(fileNameArcs, nodes);

    System.out.println("Nodes: " + nodes.length);
    for (int i = 0; i < nodes.length; i++) {
        if(nodes[i] != null) {
            System.out.println("Index: " + i + " ID: " + nodes[i].getId() + " Type: " + nodes[i].getType());
        }
    }
    System.out.println("Arcs: " + arcs.length);
    for (int i = 0; i < arcs.length; i++) {
        if(arcs[i] != null) {
            System.out.println("Index: " + i + " ID First Node: " + arcs[i].getFirstNode().getId() + " ID Second Node: " + arcs[i].getSecondNode().getId());
        }
    }
    
    Maze maze = new Maze(nodes, arcs);
    Pathfinder path = new Pathfinder(maze);
    path.findSolution(maze.getStartNode());
    Node[] solution = path.getSolution();
    if(solution[0] == null) {
        System.out.println("No solution found.");
    }
    else {
        for(int i = 0; i < solution.length; i++) {
            if(solution[i] != null) {
                if(i != solution.length - 1) {
                    System.out.print(solution[i].getId() + ", ");
                }
                else {
                    System.out.print(solution[i].getId());
                }
            }
        }
    }

    drawMaze( "Sample Maze", maze );

}
    // Draw maze to window on screen.
    // Must be called from main(); cannot be called from unit tests.
    // This function call makes a drawing window and uses the MazeDraw object to render it.
    // Requires imports: SwingUtilities, JFrame
    public static void drawMaze( String windowTitle, Maze maze ) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame( windowTitle );
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MazeDraw( maze ));
            // coordinate system starts at upper left corner
            frame.setSize(600, 450);
            frame.setLocationRelativeTo(null); // Center on screen
            frame.setVisible(true);
        });
}

