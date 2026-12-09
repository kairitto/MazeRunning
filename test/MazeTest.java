import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class MazeTest {
    Node start = new Node(1,1,1, NodeType.START);
    Node node2 = new Node(2,2,2, NodeType.REGULAR);
    Node node3 = new Node(3,3,3, NodeType.REGULAR);
    Node node4 = new Node(4,4,4, NodeType.REGULAR);
    Node end = new Node(9,9,9, NodeType.END);
    
    Arc arc1 = new Arc(start,node3,1.0);
    Arc arc2 = new Arc (start,node2,1.0);
    Arc arc3 = new Arc (node2,node4,1.0);
    Arc arc4 = new Arc (node3,node4,1.0);
    Arc arc5 = new Arc (node3,end,1.0);
    
    @Test
    void getStartNode() {
        Node[] node = new Node[]{ start, node2, node3, node4, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5 };
        Maze maze = new Maze(node, arc);
        Node startNode = maze.getStartNode();
        assertEquals(start, startNode);
    }
    
    @Test
    void noStartNode() {
        Node[] node = new Node[]{ node2, node3, node4, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5 };
        Maze maze = new Maze(node, arc);
        Node startNode = maze.getStartNode();
        assertEquals(null, startNode);
    }
    
    @Test
    void getEndNode() {
        Node[] node = new Node[]{ start, node2, node3, node4, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5 };
        Maze maze = new Maze(node, arc);
        Node endNode = maze.getEndNode();
        assertEquals(end, endNode);
    }
    
    @Test
    void noEndNode() {
        Node[] node = new Node[]{ start, node2, node3, node4 };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5 };
        Maze maze = new Maze(node, arc);
        Node endNode = maze.getEndNode();
        assertEquals(null, endNode);
    }
    
    @Test
    void getAdjNode() {
        Node[] node = new Node[]{ start, node2, node3, node4, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5 };
        Maze maze = new Maze(node, arc);
        Node[] adjNode = maze.getAdjNode(node3);
        Node[] testAdjNode = new Node[]{ start, node4, end };
        for(int i = 0; i < adjNode.length; i++) {
            assertEquals((testAdjNode[i].getId()), adjNode[i].getId());
        }
    }
    
    @Test
    void noAdjNode() {
        Node[] node = new Node[]{ start };
        Arc[] arc = new Arc[]{ };
        Maze maze = new Maze(node, arc);
        Node[] adjNode = maze.getAdjNode(node4);
        Node[] testAdjNode = new Node[]{ };
        for(int i = 0; i++ < adjNode.length; i++) {
            assertEquals((testAdjNode[i].getId()), adjNode[i].getId());
        }
    }
    
    @Test
    void getAdjNodeQty() {
        Node[] node = new Node[]{ start, node2, node3, node4, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5 };
        Maze maze = new Maze(node, arc);
        int adjNodeQty = maze.getAdjNodeQty(node3);
        assertEquals(3, adjNodeQty);
    }
    
    @Test
    void noAdjNodeQty() {
        Node[] node = new Node[]{ start };
        Arc[] arc = new Arc[]{ };
        Maze maze = new Maze(node, arc);
        int adjNodeQty = maze.getAdjNodeQty(node4);
        assertEquals(0, adjNodeQty);
    }
    
    @Test
    void getNextNode() {
        Node[] node = new Node[]{ start, node2, node3, node4, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5 };
        Maze maze = new Maze(node, arc);
        start.setNodeState(Node.NodeState.VISITED);
        node4.setNodeState(Node.NodeState.VISITED);
        Node nextNode = maze.getNextNode(maze.getAdjNode(node3));
        assertEquals(end, nextNode);
    }
    
    @Test
    void noNextNode() {
        Node[] node = new Node[]{ start, node2, node3, node4, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5 };
        Maze maze = new Maze(node, arc);
        start.setNodeState(Node.NodeState.VISITED);
        node4.setNodeState(Node.NodeState.VISITED);
        end.setNodeState(Node.NodeState.VISITED);
        Node nextNode = maze.getNextNode(maze.getAdjNode(node3));
        assertEquals(null, nextNode);
    }
}