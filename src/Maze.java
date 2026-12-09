public class Maze {
    Node[] nodes;
    Arc[] arcs;
    
    public Maze(Node[] nodeArr, Arc[] arcArr) {
        nodes = nodeArr;
        arcs = arcArr;
    }
    
    public Node getStartNode() {
        for(int i = 0; i < nodes.length; i++) {
            if(nodes[i].getType() == NodeType.START) {
                return nodes[i];
            }
        }
        return null;
    }
    
    public Node getEndNode() {
        for(int i = 0; i < nodes.length; i++) {
            if(nodes[i].getType() == NodeType.END) {
                return nodes[i];
            }
        }
        return null;
    }
    
    // JS: I think this should be private, as I can't imagine it's useful to the public.  
    public int getAdjNodeQty(Node node)
    {
        int adjQty = 0;
        for(int i = 0; i < arcs.length; i++) {
            if(arcs[i] != null) {
                if(arcs[i].getFirstNode() == node || arcs[i].getSecondNode() == node) {
                    adjQty++;
                }
            }
        }
        return adjQty;
    }
    
    // JS: excellent method, a very good one to have here.   
    // A good example of hiding complexity, both of the data structure and the first/second node aspect of the arcs.  
    public Node[] getAdjNode(Node node)
    {
        int allAdjNode = getAdjNodeQty(node);
        Node[] adjNode = new Node[allAdjNode];
        
        int adjNodeIndex = 0;
        
        for(int i = 0; i < arcs.length; i++) {
            if(arcs[i].getFirstNode() == node) {
                adjNode[adjNodeIndex++] = arcs[i].getSecondNode();
            }
            else if(arcs[i].getSecondNode() == node) {
                adjNode[adjNodeIndex++] = arcs[i].getFirstNode();
            }
        }
        return adjNode;
    }
    
    // JS: I think this method belongs in the Pathfinder, if anywhere.
    // Its content gives it away: it has to do with the current path. 
    // That is a concern opf the pathfinder, not part of the structure of the graph.  
    public Node getNextNode(Node[] adjNodes) {
        for(int i = 0; i < adjNodes.length; i++) {
            if(adjNodes[i] != null) {
                if(adjNodes[i].getNodeState() == Node.NodeState.NOT_VISITED) {
                    return adjNodes[i];
                }
            }
        }
        return null;
    }
}