public class Pathfinder {
    private int stepsIndex;
    private Node[] solution;
    private boolean solutionFound;
    Node startNode;
    Node endNode;
    Maze maze;
    
    public Pathfinder(Maze currentMaze) {
        maze = currentMaze;
        stepsIndex = 1;
        solutionFound = false;
        startNode = maze.getStartNode();
        endNode = maze.getEndNode();
    }
    
    public Node[] getSolution() {
        return solution;
    }

    public void findSolution(Node currentNode) {
        if(currentNode == null)
        {
            solution = new Node[]{ null };
            return;
        }
        Node[] adjNode = maze.getAdjNode(currentNode);
        currentNode.setNodeState(Node.NodeState.VISITED);
        while(true) {
            Node nextNode = maze.getNextNode(adjNode);
            if(nextNode == null) {
                stepsIndex--;
                if(currentNode == startNode) {
                    solution = new Node[]{ null };
                }
                return;
            }
            else if(nextNode.getType() == NodeType.END)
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