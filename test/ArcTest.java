import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class ArcTest {
    @Test
    void testToString() {
        Node node1 = new Node(1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node(4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node(7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        Arc arc1 = new Arc(node1, node3, 1.0);
        Arc arc2 = new Arc(node3, node2, 1.0);


        assertEquals("First: 1 Second: 7 Length: 1.0", arc1.toString());
        assertEquals("First: 7 Second: 4 Length: 1.0", arc2.toString());

    }

    @Test
    void testDoesItArc() {
        Node node1 = new Node(1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node(4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node(7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        Arc arc1 = new Arc(node1, node3, 1.0);
        Arc arc2 = new Arc(node3, node2, 1.0);

        assertEquals(node1, arc1.getFirstNode());
        assertEquals(node3, arc1.getSecondNode());
        assertEquals(node3, arc2.getFirstNode());
        assertEquals(node2, arc2.getSecondNode());

        assertEquals(1.0, arc1.getArcLength());
        assertEquals(1.0, arc2.getArcLength());
    }

    @Test
    void testGetFirstNode() {
        Node node1 = new Node(1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node(4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node(7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        Arc arc1 = new Arc(node1, node3, 1.0);
        Arc arc2 = new Arc(node3, node2, 1.0);

        assertEquals(node1, arc1.getFirstNode());
        assertEquals(node3, arc2.getFirstNode());
    }


    @Test
    void testGetSecondNode() {
        Node node1 = new Node(1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node(4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node(7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        Arc arc1 = new Arc(node1, node3, 1.0);
        Arc arc2 = new Arc(node3, node2, 1.0);

        assertEquals(node3, arc1.getSecondNode());
        assertEquals(node2, arc2.getSecondNode());
    }

    @Test
    void testArcLength() {
        Node node1 = new Node(1, 2, 3, MazeFilesReader.NodeType.START);
        Node node2 = new Node(4, 5, 6, MazeFilesReader.NodeType.END);
        Node node3 = new Node(7, 8, 9, MazeFilesReader.NodeType.REGULAR);

        Arc arc1 = new Arc(node1, node3, 1.0);
        Arc arc2 = new Arc(node3, node2, 1.0);

        assertEquals(1.0, arc1.getArcLength());
        assertEquals(1.0, arc2.getArcLength());
    }

}