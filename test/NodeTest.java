import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class NodeTest
{
    @Test
    void testToString() {
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        assertEquals("Node ID: 1 Location: 2,3 Type: START", node1.toString());
        assertEquals("Node ID: 4 Location: 5,6 Type: END", node2.toString());
        assertEquals("Node ID: 7 Location: 8,9 Type: REGULAR", node3.toString());
    }

    @Test
    void testDoesItNode(){
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        assertEquals(1, node1.getId());
        assertEquals(2, node1.getX());
        assertEquals(3, node1.getY());

        assertEquals(4, node2.getId());
        assertEquals(5, node2.getX());
        assertEquals(6, node2.getY());

        assertEquals(7, node3.getId());
        assertEquals(8, node3.getX());
        assertEquals(9, node3.getY());
    }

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

    @Test
    void testGetId(){
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        assertEquals(1, node1.getId());
        assertEquals(4, node2.getId());
        assertEquals(7, node3.getId());
    }

    @Test
    void testGetType(){
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        assertEquals(MazeFilesReader.NodeType.START, node1.getType());
        assertEquals(MazeFilesReader.NodeType.END, node2.getType());
        assertEquals(MazeFilesReader.NodeType.REGULAR, node3.getType());
    }

    @Test
    void testGetX(){
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        assertEquals(2, node1.getX());
        assertEquals(5, node2.getX());
        assertEquals(8, node3.getX());
    }

    @Test
    void testGetY(){
        Node node1 = new Node (1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node (4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node (7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        assertEquals(3, node1.getY());
        assertEquals(6, node2.getY());
        assertEquals(9, node3.getY());
    }


}