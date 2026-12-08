import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class NodeStateTest {

    @Test
    void testDefaultVisitation(){
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        assertEquals(Node.NodeState.NOT_VISITED, node1.getNodeState());
        assertEquals(Node.NodeState.NOT_VISITED, node2.getNodeState());
        assertEquals(Node.NodeState.NOT_VISITED, node3.getNodeState());
    }

    @Test
    void testSetVisitation(){
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        node1.setNodeState(Node.NodeState.VISITED);
        node2.setNodeState(Node.NodeState.VISITED);
        node3.setNodeState(Node.NodeState.VISITED);

        assertEquals(Node.NodeState.VISITED, node1.getNodeState());
        assertEquals(Node.NodeState.VISITED, node2.getNodeState());
        assertEquals(Node.NodeState.VISITED, node3.getNodeState());
    }

    @Test
    void testFlipToVisited(){
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        node1.setNodeState(Node.NodeState.VISITED);

        assertEquals(Node.NodeState.VISITED, node1.getNodeState());
        assertEquals(Node.NodeState.NOT_VISITED, node2.getNodeState());
        assertEquals(Node.NodeState.NOT_VISITED, node3.getNodeState());

    }
}