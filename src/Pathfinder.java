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

    // JS: It is obvious that a lot of care and thought and work went into this solver, and from the tests I did, it works!
    // It was really interesting to read, because what you have done is combine some elements of a recursive solution
    // with some elements of a non-recursive solution based on a data structure called a stack. The array you are trying
    // to manage here, with the solution nodes, is essentially a stack.  Your getNextNode method would be vital to a 
    // stack-based solution but, as I note below, is not actually needed for a recursive one.  
    // If you wanted to generate a solution array (which so far as I can see is used only for debugging) 
    // it would have been a lot simpler to simply have each node keep track of the previous node ID in the current path. 
    // Then you could generate an array after the fact, or else not bother with the array and just walk back through the nodes.
     
    public void findSolution(Node currentNode) {
        if(currentNode == null)
        {
            solution = new Node[]{ null };
            return;
        }
        Node[] adjNode = maze.getAdjNode(currentNode);
        currentNode.setNodeState(Node.NodeState.VISITED);

        // JS: From what I can tell, the combination of the while loop plus getNextNode basically 
        // iterates over the adjacent nodes array.  It would be a lot clearer and simpler to just do that,
        // in for loop.  while(true) is very dangerous and often hard to puzzle out: when exactly does it quit,
        // and arae we sure it ever does?   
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
                // JS: I am not really following the increments and decrements of the stepsIndex here. 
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
            
            // JS: If a solution is not found, shouldn't we be removing this node from the solution?
            if(solutionFound) {
                solution[stepsIndex] = currentNode;
                stepsIndex--;
                return;
            }
        }
    }
}