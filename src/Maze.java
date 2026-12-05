public class Maze {
    Node[] nodes;
    Arc[] arcs;
    
    public Maze(Node[] nodes, Arc[] arcs) {
        this.nodes = nodes;
        this.arcs = arcs;
    }
    
    public Node getStartNode() {
        for(int i = 0; i < nodes.length; i++) {
            if(nodes[i].getType() == Node.NodeType.START) { //fix with enum
                return nodes[i];
            }
        }
        return null;
    }
    
    public Node getEndNode() {
        for(int i = 0; i < nodes.length; i++) {
            if(nodes[i].getType() == Node.NodeType.END) { //fix with enum
                return nodes[i];
            }
        }
        return null;
    }
    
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