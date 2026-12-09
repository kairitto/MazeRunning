import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PathfinderTest
{
    Node start = new Node(1,1,1, NodeType.START);
    Node node2 = new Node(2,2,2, NodeType.REGULAR);
    Node node3 = new Node(3,3,3, NodeType.REGULAR);
    Node node4 = new Node(4,4,4, NodeType.REGULAR);
    Node node5 = new Node(5,5,5, NodeType.REGULAR);
    Node node6 = new Node(6,6,6, NodeType.REGULAR);
    Node node7 = new Node(7,7,7, NodeType.REGULAR);
    Node node8 = new Node(8,8,8, NodeType.REGULAR);
    Node end = new Node(9,9,9, NodeType.END);
    
    Arc arc1 = new Arc(start,node3,1.0);
    Arc arc2 = new Arc (start,node2,1.0);
    Arc arc3 = new Arc (node2,node4,1.0);
    Arc arc4 = new Arc (node3,node4,1.0);
    Arc arc5 = new Arc (node4,node5,1.0);
    Arc arc6 = new Arc (node5,node6,1.0);
    Arc arc7 = new Arc (node6,node7,1.0);
    Arc arc8 = new Arc (node6,node8,1.0);
    Arc arc9 = new Arc (node8, end,1.0);
    
    @Test
    void getSolution() {
        Node[] node = new Node[]{ start, node2, node3, node4, node5, node6, node7,  node8, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5, arc6, arc7, arc8, arc9 };
        Maze maze = new Maze(node, arc);
        Pathfinder path = new Pathfinder(maze);
        path.findSolution(maze.getStartNode());
        Node[] solution = path.getSolution();
        Node[] testSolution = new Node[] { start, node3, node4, node5, node6, node8, end };
        for(int i = 0; i < solution.length; i++) {
            assertEquals((testSolution[i].getId()), solution[i].getId());
        }
    }
    
    @Test
    void getNoSolution() {
        Node[] node = new Node[]{ start, node2, node3, node4, node5, node6, node7,  node8, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5, arc7, arc8, arc9 };
        Maze maze = new Maze(node, arc);
        Pathfinder path = new Pathfinder(maze);
        path.findSolution(maze.getStartNode());
        Node[] solution = path.getSolution();
        assertEquals(null, solution[0]);
        assertEquals(1, solution.length);
    }
    
    @Test
    void noEnd() {
        Node[] node = new Node[]{ start, node2, node3, node4, node5, node6, node7,  node8, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5, arc6, arc7, arc8 };
        Maze maze = new Maze(node, arc);
        Pathfinder path = new Pathfinder(maze);
        path.findSolution(maze.getStartNode());
        Node[] solution = path.getSolution();
        assertEquals(null, solution[0]);
        assertEquals(1, solution.length);
    }
    
    @Test
    void noStart() {
        Node[] node = new Node[]{ node2, node3, node4, node5, node6, node7,  node8, end };
        Arc[] arc = new Arc[]{ arc1, arc2, arc3, arc4, arc5, arc6, arc7, arc8 };
        Maze maze = new Maze(node, arc);
        Pathfinder path = new Pathfinder(maze);
        path.findSolution(maze.getStartNode());
        Node[] solution = path.getSolution();
        assertEquals(null, solution[0]);
        assertEquals(1, solution.length);
    }
    
    @Test
    void noAdj() {
        Node[] node = new Node[]{ start };
        Arc[] arc = new Arc[]{  };
        Maze maze = new Maze(node, arc);
        Pathfinder path = new Pathfinder(maze);
        path.findSolution(maze.getStartNode());
        Node[] solution = path.getSolution();
        assertEquals(null, solution[0]);
        assertEquals(1, solution.length);
    }
}