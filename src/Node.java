import java.awt.*;

public class Node {
    private int id;
    private int xVal;
    private int yVal;

    public enum NodeState {VISITED, NOT_VISITED}

    ;
    private NodeState nodeState;
    private NodeType type;

    public Node(int nodeId, int nodeX, int nodeY, NodeType nodeType) {
        id = nodeId;
        xVal = nodeX;
        yVal = nodeY;
        nodeState = NodeState.NOT_VISITED;
        type = nodeType;
    }

    public String toString() {
        return "Node ID: " + id + " Location: " + xVal + "," + yVal + " Type: " + type;
    }

    public int getId() {
        return id;
    }

    public int getyVal() {
        return yVal;
    }

    public int getxVal() {
        return xVal;
    }

    public NodeType getType() {
        return type;
    }

    public NodeState getNodeState() {
        return nodeState;
    }

    public void setNodeState(NodeState nodeState) {
        this.nodeState = nodeState;
    }

    }
