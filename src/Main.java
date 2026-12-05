public static void main(String [] args) {
    //sample input: ..\Node\sample_maze.nodes.txt & change all "nodes" to "arcs" for the second line
    Scanner scanner = new Scanner(System.in);
    System.out.println("Please enter the file name for Nodes: ");
    String fileNameNodes = scanner.nextLine();
    System.out.println("Please enter the file name for Arcs: ");
    String fileNameArcs = scanner.nextLine();
    
    FileHandler fileHans = new FileHandler();
    Node[] nodes = fileHans.readNodes(fileNameNodes);
    Arc[] arcs = fileHans.readArcs(fileNameArcs, nodes);

    System.out.println("Nodes: " + nodes.length);
    for (int i = 0; i < nodes.length; i++) {
        if(nodes[i] != null) {
            System.out.println("Index: " + i + " " + nodes[i].getId());
        }
    }
    System.out.println("Arcs: " + arcs.length);
    for (int i = 0; i < arcs.length; i++) {
        if(arcs[i] != null) {
            System.out.println("Index: " + i + " " + arcs[i].getFirstNode().getId() + " " + arcs[i].getSecondNode().getId());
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
}
