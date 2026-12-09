import org.junit.jupiter.api.Test;
import java.awt.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MazeDrawTest {
    @Test 
    void testCorrectNodeColors() {
      Node startNode = new Node(1, 0, 0, NodeType.START);
      Node endNode = new Node(2, 1, 1, NodeType.END);
      Node regularNode = new Node(3, 2, 2, NodeType.REGULAR);
      assertEquals(Color.RED, MazeDraw.getNodeColor(startNode), "Start node should be red");
      assertEquals(Color.BLUE, MazeDraw.getNodeColor(endNode), "End node should be blue");
      assertEquals(Color.BLACK, MazeDraw.getNodeColor(regularNode), "Regular/unvisited node should be black");
    }
    @Test 
    void testVisitedNodeColor() {
      Node visitedNode = new Node(4, 3, 3, NodeType.REGULAR);
      visitedNode.setNodeState(Node.NodeState.VISITED);
      assertEquals(Color.GREEN, MazeDraw.getNodeColor(visitedNode), "Visited node should be green");
    }
    @Test 
    void testArcandNodeConnect() {
      Node node1 = new Node(5, 0, 0, NodeType.START);
      Node node2 = new Node(6, 1, 1, NodeType.END);
      Arc arc = new Arc(node1, node2, 5);
      Maze maze = new Maze(new Node[]{node1, node2}, new Arc[]{arc});
      MazeDraw mazeDraw = new MazeDraw(maze);
      assertEquals(0, arc.getFirstNode().getxVal(), "Arc start node x-coordinate should be 0");
      assertEquals(0, arc.getFirstNode().getyVal(), "Arc start node y-coordinate should be 0");
      assertEquals(1, arc.getSecondNode().getxVal(), "Arc end node x-coordinate should be 1");
      assertEquals(1, arc.getSecondNode().getyVal(), "Arc end node y-coordinate should be 1");
    }
    @Test 
    void testMazeDrawInitialization() {
      Node [] nodes = {new Node(1, 0, 0, NodeType.START), new Node(2, 1, 1, NodeType.END)};
      Arc [] arcs = {new Arc(nodes[0], nodes[1], 5)};
      Maze maze = new Maze(nodes, arcs);   
      MazeDraw mazeDraw = new MazeDraw(maze);
      assertEquals(maze, mazeDraw.getMaze(), "MazeDraw should be initialized with the correct maze");
    }
}