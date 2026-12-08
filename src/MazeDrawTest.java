import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class MazeDrawTest {
    @Test 
    void testCorrectNodeColors() {
      Node startNode = new Node(1, 0, 0, Node.NodeType.START);
      Node endNode = new Node(2, 1, 1, Node.NodeType.END);
      Node regularNode = new Node(3, 2, 2, Node.NodeType.REGULAR);
      assertEquals(Color.RED, startNode.getNodeColor(), "Start node should be red");
      assertEquals(Color.BLUE, endNode.getNodeColor(), "End node should be blue");
      assertEquals(Color.BLACK, regularNode.getNodeColor(), "Regular/unvisited node should be black");
    }
    @Test 
    void testVisitedNodeColor() {
      Node visitedNode = new Node(4, 3, 3, Node.NodeType.REGULAR);
      visitedNode.setNodeState(Node.NodeState.VISITED);
      assertEquals(Color.GREEN, visitedNode.getNodeColor(), "Visited node should be green");
    }
    @Test 
    void testArcandNodeConnect() {
      Node node1 = new Node(5, 0, 0, Node.NodeType.START);
      Node node2 = new Node(6, 1, 1, Node.NodeType.END);
      Arc arc = new Arc(node1, node2, 5);
      Maze maze = new Maze(new Node[]{node1, node2}, new Arc[]{arc});
      MazeDraw mazeDraw = new MazeDraw(maze);
      assertEquals(0, arc.startNode.getX(), "Arc start node x-coordinate should be 0");
      assertEquals(0, arc.startNode.getY(), "Arc start node y-coordinate should be 0");
      assertEquals(1, arc.endNode.getX(), "Arc end node x-coordinate should be 1");
      assertEquals(1, arc.endNode.getY(), "Arc end node y-coordinate should be 1");
    }
    @Test 
    void testMazeDrawInitialization() {
      Node [] nodes = {new Node(1, 0, 0, Node.NodeType.START), new Node(2, 1, 1, Node.NodeType.END)};
      Arc [] arcs = {new Arc(nodes[0], nodes[1], 5)};
      Maze maze = new Maze(nodes, arcs);   
      MazeDraw mazeDraw = new MazeDraw(maze);
      assertEquals(maze, mazeDraw.getMaze(), "MazeDraw should be initialized with the correct maze");
    }
}