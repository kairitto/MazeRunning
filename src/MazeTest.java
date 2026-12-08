import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;
 class MazeTest {
 private Node startNode;
 private Node endNode;
 private Node regularNode;
 private Maze maze; 
 private Arc arc1;
 private Arc arc2;

 @Test
 void setupMaze() {
   startNode = new Node(1, 0, 0, Node.NodeType.START);
   endNode = new Node(2, 1, 1, Node.NodeType.END);
   regularNode = new Node(3, 2, 2, Node.NodeType.REGULAR);
   Arc [] arcs = new Arc[2];
   Node [] nodes = new Node[2];
   arc1 = new Arc(startNode, regularNode, 5);
   arc2 = new Arc(regularNode, endNode, 5);
   maze = new Maze(new Node[]{startNode, regularNode, endNode}, new Arc[]{arc1, arc2});
 }
 @Test
 void testgetStartNode() {
   setupMaze();
   assertSame(startNode, maze.getStartNode(), "getStartNode should return the start node");
 }
 @Test
 void testgetEndNode() {
    setupMaze();
    assertSame(endNode, maze.getEndNode(), "getEndNode should return the end node");
    }
 @Test 
 void testgetAdjNodeQty() {
    setupMaze();
    assertEquals(1, maze.getAdjNodeQty(startNode), "Start node should have 1 adjacent node");
    assertEquals(2, maze.getAdjNodeQty(regularNode), "Regular node should have 2 adjacent nodes");
    assertEquals(1, maze.getAdjNodeQty(endNode), "End node should have 1 adjacent node");
 }
 @Test 
 void testgetAdjNodeCountNodeMatches(){
    setupMaze();
    assertEquals(1, maze.getAdjNodeQty(startNode), "Start node should have 1 adjacent node");
    assertEquals(2, maze.getAdjNodeQty(regularNode), "Regular node should have 2 adjacent nodes");
    assertEquals(1, maze.getAdjNodeQty(endNode), "End node should have 1 adjacent node");
 }
 @Test 
 void testAdjNodeCountNodeDoesNotMatch(){
    setupMaze();
    assertEquals(0, maze.getAdjNodeQty(new Node(4, 3, 3, Node.NodeType.REGULAR)), "Node not in maze should have 0 adjacent nodes");
 }
 @Test 
 void testgetAdjNode() {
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
