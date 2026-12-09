import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNull;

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


    // Keira's tests:

    private Node startNode;
    private Node endNode;
    private Node regularNode;
    private Maze maze;
    private Arc arcA;
    private Arc arcB;

    @Test
    void setupMaze() {
        startNode = new Node(1, 0, 0, NodeType.START);
        endNode = new Node(2, 1, 1, NodeType.END);
        regularNode = new Node(3, 2, 2, NodeType.REGULAR);
        Arc [] arcs = new Arc[2];
        Node [] nodes = new Node[2];
        arcA = new Arc(startNode, regularNode, 5);
        arcB = new Arc(regularNode, endNode, 5);
        maze = new Maze(new Node[]{startNode, regularNode, endNode}, new Arc[]{arcA, arcB});
    }
    @Test
    void testGetStartNode() {
        setupMaze();
        assertSame(startNode, maze.getStartNode(), "getStartNode should return the start node");
    }
    @Test
    void testGetEndNode() {
        setupMaze();
        assertSame(endNode, maze.getEndNode(), "getEndNode should return the end node");
    }
    @Test
    void testGetAdjNodeQty() {
        setupMaze();
        assertEquals(1, maze.getAdjNodeQty(startNode), "Start node should have 1 adjacent node");
        assertEquals(2, maze.getAdjNodeQty(regularNode), "Regular node should have 2 adjacent nodes");
        assertEquals(1, maze.getAdjNodeQty(endNode), "End node should have 1 adjacent node");
    }
    @Test
    void testGetAdjNodeCountNodeMatches(){
        setupMaze();
        assertEquals(1, maze.getAdjNodeQty(startNode), "Start node should have 1 adjacent node");
        assertEquals(2, maze.getAdjNodeQty(regularNode), "Regular node should have 2 adjacent nodes");
        assertEquals(1, maze.getAdjNodeQty(endNode), "End node should have 1 adjacent node");
    }
    @Test
    void testAdjNodeCountNodeDoesNotMatch(){
        setupMaze();
        assertEquals(0, maze.getAdjNodeQty(new Node(4, 3, 3, NodeType.REGULAR)), "Node not in maze should have 0 adjacent nodes");
    }
    @Test
    void testGetAdjNode() {
        setupMaze();
        Node[] adjNodesStart = maze.getAdjNode(startNode);
        assertEquals(1, adjNodesStart.length, "Start node should have 1 adjacent node");
        assertSame(regularNode, adjNodesStart[0], "Start node's adjacent node should be the regular node");

        Node[] adjNodesRegular = maze.getAdjNode(regularNode);
        assertEquals(2, adjNodesRegular.length, "Regular node should have 2 adjacent nodes");
        assertTrue((adjNodesRegular[0] == startNode && adjNodesRegular[1] == endNode) ||
                        (adjNodesRegular[0] == endNode && adjNodesRegular[1] == startNode),
                "Regular node's adjacent nodes should be the start and end nodes");

        Node[] adjNodesEnd = maze.getAdjNode(endNode);
        assertEquals(1, adjNodesEnd.length, "End node should have 1 adjacent node");
        assertSame(regularNode, adjNodesEnd[0], "End node's adjacent node should be the regular node");
    }
    @Test
    void testGetAdjNodeReturnsAllConnectedNeighbors(){
        setupMaze();
        Node[] adjNodesRegular = maze.getAdjNode(regularNode);
        assertEquals(2, adjNodesRegular.length, "Regular node should have 2 adjacent nodes");
        assertTrue((adjNodesRegular[0] == startNode && adjNodesRegular[1] == endNode) ||
                        (adjNodesRegular[0] == endNode && adjNodesRegular[1] == startNode),
                "Regular node's adjacent nodes should be the start and end nodes");
    }
    @Test
    void testGetNextNodeReturnsFirstNotVisitedNode(){
        setupMaze();
        regularNode.setNodeState(Node.NodeState.NOT_VISITED);
        endNode.setNodeState(Node.NodeState.NOT_VISITED);
        Node[] adjNodesRegular = maze.getAdjNode(regularNode);
        Node nextNode = maze.getNextNode(adjNodesRegular);
        assertTrue(nextNode == startNode || nextNode == endNode, "Next node should be one of the adjacent nodes that is not visited");
    }
    @Test
    void testGetNextNodeReturnsNullWhenAllVisited(){
        setupMaze();
        startNode.setNodeState(Node.NodeState.VISITED);
        endNode.setNodeState(Node.NodeState.VISITED);
        Node[] adjNodesRegular = maze.getAdjNode(regularNode);
        Node nextNode = maze.getNextNode(adjNodesRegular);
        assertNull(nextNode, "Next node should be null when all adjacent nodes are visited");
    }
    @Test
    void testGetNextNodeReturnsNullWhenNoAdjacentNodes(){
        setupMaze();
        Node[] adjNodesRegular = maze.getAdjNode(regularNode);
        Node nextNode = maze.getNextNode(adjNodesRegular);
        assertNull(nextNode, "Next node should be null when there are no adjacent nodes");
    }

}