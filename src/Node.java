public class Node {
    private int id;
    private int x;
    private int y;
    enum NodeState { VISITED, NOT_VISITED };
    enum NodeType { REGULAR, START, END }
    private NodeState nodeState;
    private NodeType type;

    public Node(int id, int x, int y, NodeType type) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.type = type;
        this.nodeState = NodeState.NOT_VISITED;
    }

    public String toString() {
        return "Node ID: " + id + " Location: " + x + "," + y + " Type: " + type;
        }
    
    public int getId() {
        return id;
    }
    
    public int getY() {
        return y;
    }
    
    public int getX() {
        return x;
    }
    
    public NodeState getNodeState() {
        return nodeState;
    }
    
    public NodeType getType() {
        return type;
    }
    
    public void setNodeState(NodeState nodeState) {
        this.nodeState = nodeState;
    }
}
