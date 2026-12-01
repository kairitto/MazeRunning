public class Pathfinder {
    //used int[] to simulate nodes/arcs to be able to run and test, to be changed
    private int steps;
    private int index;
    private int startNode;
    private int endNode;
    private int[] unviableNodes;
    private int[] solution;
    private boolean solutionFound;

// JS: Nice comment, and good technique.
    //this is simulating nodes/arcs, to be deleted
    private int[] nodes = new int[]{ 1, 2, 3, 4, 5, 6, 7, 8, 9 };
    private int[] arc1 = new int[]{ 1, 1, 2, 3, 4, 5, 6, 6, 8 };
    private int[] arc2 = new int[]{ 3, 2, 4, 4, 5, 6, 7, 8, 9 };
    
    public Pathfinder(int start, int end) {
        steps = 1;
        this.startNode = start;
        this.endNode = end;
        this.unviableNodes = new int[nodes.length];
        this.unviableNodes[0] = startNode;
        this.index = 1;
        solutionFound = false;
    }
    
    public int[] getSolution()
    {
        return solution;
    }
    
// JS: You are actually quite close here to deriving a non-recursive solution to this
// problem, using a stack. I am hoping we have time to discuss this in class, but if 
// we do not, I can discuss it with you in lab.
// For a recursive solution you are doing a bit more work than you need to.
// You have the maze structure and you control it, so you can make use of it here.
// the solver does not hve to keep its own list of unviable nodes or nodes in the path.
// You can record this with the nodes in the maze.   
    public void findSolution(int lastNode, int currentNode) {
        int[] nodePossible = findNextNode(currentNode);
        for(int i = 0; i < nodePossible.length; i++)
        {
            if(isNewNode(nodePossible[i]))
            {
                unviableNodes[index++] = nodePossible[i];
                if(nodePossible[i] == endNode) {
                    steps++;
                    solutionFound = true;
                    solution = new int[steps];
                    steps--;
                    
                    solution[steps] = nodePossible[i];
                    steps--;
                    
                    solution[steps] = currentNode;
                    steps--;
                    return;
                }
                steps++;
// JS: try having findSolution return a boolean value indicating whether it found=
// its way out.   
                findSolution(currentNode, nodePossible[i]);
                if(solutionFound) {
                    solution[steps] = currentNode;
                    steps--;
                    return;
                }
            }
        }
        steps--;
        if(currentNode == startNode) {
            solution = new int[]{ -1 };
        }
    }
    
// JS: this method is hard to follow.  In a code review I would "send it back" for that reason.
// The allocation of int[4] is very suspicious; you can't make this type of assumption.
// I THINK what this method is doing is returning a list of nodes which are adjacent
// to currentNode.  That can be done more simply than you are doing here: just look along
// the list of arcs.  (it may help to have a method in your arc class which states whether
// a given arc is incident to a particular node, and another method to return the other node.)
// But a big thing to note: if in fact this is what you are doing, consider that the topology
// of the maze does not change! In other words, the 'find adjacent nodes' can and should be
// done once, for each node, before you start trying to find your way out. 
    public int[] findNextNode(int currentNode) {
        int[] index = new int[4];
        int arcIndexNum = 0;
        int indexFound = 0;
        for(int i = 0; i < arc1.length; i++) {
            if(currentNode == arc1[i] || currentNode == arc2[i]) {
                index[arcIndexNum++] = i;
                indexFound++;
            }
        }
        
        int[] possibleNodes = new int[indexFound];
        if(indexFound != 0) {
            for(int i = 0; i < possibleNodes.length; i++) {
                if(arc1[index[i]] != currentNode) {
                    possibleNodes[i] = arc1[index[i]];
                }
                else {
                    possibleNodes[i] = arc2[index[i]];
                }
            }
            return possibleNodes;
        }
        else {
            return new int[]{ -1 };
        }
    }
    
    public boolean isNewNode(int node) {
        for(int i = 0; i < unviableNodes.length; i++) {
            if(node == unviableNodes[i]) {
                return false;
            }
        }
        return true;
    }
}