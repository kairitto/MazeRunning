import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class NodeTest
{
    @Test
    void testToString() {
        Node node1 = new Node (1, 2, 3, NodeType.START);
        Node node2 = new Node (4, 5, 6, NodeType.END);
        Node node3 = new Node (7, 8, 9, NodeType.REGULAR);

        assertEquals("Node ID: 1 Location: 2,3 Type: START", node1.toString());
        assertEquals("Node ID: 4 Location: 5,6 Type: END", node2.toString());
        assertEquals("Node ID: 7 Location: 8,9 Type: REGULAR", node3.toString());
    }

    @Test
    void testDoesItNode(){
        Node node1 = new Node (1, 2, 3, NodeType.START);
        Node node2 = new Node (4, 5, 6, NodeType.END);
        Node node3 = new Node (7, 8, 9, NodeType.REGULAR);

        assertEquals(1, node1.getId());
        assertEquals(2, node1.getxVal());
        assertEquals(3, node1.getyVal());

        assertEquals(4, node2.getId());
        assertEquals(5, node2.getxVal());
        assertEquals(6, node2.getyVal());

        assertEquals(7, node3.getId());
        assertEquals(8, node3.getxVal());
        assertEquals(9, node3.getyVal());
    }

    @Test
    void testGetId(){
        Node node1 = new Node (1, 2, 3, NodeType.START);
        Node node2 = new Node (4, 5, 6, NodeType.END);
        Node node3 = new Node (7, 8, 9, NodeType.REGULAR);

        assertEquals(1, node1.getId());
        assertEquals(4, node2.getId());
        assertEquals(7, node3.getId());
    }

    @Test
    void testGetType(){
        Node node1 = new Node (1, 2, 3, NodeType.START);
        Node node2 = new Node (4, 5, 6, NodeType.END);
        Node node3 = new Node (7, 8, 9, NodeType.REGULAR);

        assertEquals(NodeType.START, node1.getType());
        assertEquals(NodeType.END, node2.getType());
        assertEquals(NodeType.REGULAR, node3.getType());
    }

    @Test
    void testGetX(){
        Node node1 = new Node (1, 2, 3, NodeType.START);
        Node node2 = new Node (4, 5, 6, NodeType.END);
        Node node3 = new Node (7, 8, 9, NodeType.REGULAR);

        assertEquals(2, node1.getxVal());
        assertEquals(5, node2.getxVal());
        assertEquals(8, node3.getxVal());
    }

    @Test
    void testGetY(){
        Node node1 = new Node (1, 2, 3, NodeType.START);
        Node node2 = new Node (4, 5, 6, NodeType.END);
        Node node3 = new Node (7, 8, 9, NodeType.REGULAR);

        assertEquals(3, node1.getyVal());
        assertEquals(6, node2.getyVal());
        assertEquals(9, node3.getyVal());
    }


}