public class Pathfinder {
    //used int[] to simulate nodes/arcs to be able to run and test, to be changed
    private int stepsIndex;
    private Node[] solution;
    private boolean solutionFound;
    Node startNode;
    Node endNode;
    Maze maze;
    
    public Pathfinder(Maze maze) {
        this.maze = maze;
        stepsIndex = 1;
        solutionFound = false;
        this.startNode = maze.getStartNode();
        this.endNode = maze.getEndNode();
    }
    
    public Node[] getSolution() {
        return solution;
    }
    
    public void findSolution(Node currentNode) {
        Node[] adjNode = maze.getAdjNode(currentNode);
        currentNode.setNodeState(Node.NodeState.VISITED);
        while(true) {
            System.out.println(currentNode.getId());
            Node nextNode = maze.getNextNode(adjNode);
            if(nextNode == null) {
                stepsIndex--;
                if(currentNode == startNode) {
                    solution = new Node[]{ null };
                }
                return;
            }
            else if(nextNode.getType() == MazeFilesReader.NodeType.END)
            {
                stepsIndex++;
                solutionFound = true;
                solution = new Node[stepsIndex];
                stepsIndex--;
                
                solution[stepsIndex] = nextNode;
                stepsIndex--;
                
                solution[stepsIndex] = currentNode;
                stepsIndex--;
                return;
            }
            stepsIndex++;
            findSolution(nextNode);
            
            if(solutionFound) {
                solution[stepsIndex] = currentNode;
                stepsIndex--;
                return;
            }
        }
    }
}