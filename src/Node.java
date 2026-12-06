public class Node {
    private int id;
    private int x;
    private int y;
    enum NodeState { VISITED, NOT_VISITED };
    private NodeState nodeState;
    private MazeFilesReader.NodeType type;

    public Node(int id, int x, int y, MazeFilesReader.NodeType type) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.nodeState = NodeState.NOT_VISITED;
        this.type = type;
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

    public MazeFilesReader.NodeType getType(){ return type; }
    
    public NodeState getNodeState() {
        return nodeState;
    }
    
    public void setNodeState(NodeState nodeState) {
        this.nodeState = nodeState;
    }
}
