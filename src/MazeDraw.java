//
// MazeDraw
// Maze draw draws Maze objects to a 2-D window.
// It is an extension of JPanel, a basic class in a windowing library called Swing.
// The main routine, paintComponent, is a "callback," invoked by the graphics
// framework when the window needs to be drawn.
// MazeDraw assumes you have a class called Maze which stores your maze. If you
// prefer to call your maze something else, replace accordingly.
// Included here is the basic setup for the drawing, and three utility routines,
// two for nodes (you can draw them either as circles or squares), and one for arcs.
// Make your own choices for colors.  If you are so inclined, by all means improve
// the look of this drawing code as much as you wish.  But the code here is enough
// to do the assignment.  You will need to fill in the parts where you get the actual
// node and arc data from your maze object.  These are indicated with comments.

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import javax.swing.*;

public class MazeDraw extends JPanel {

    // The maze being drawn; provided to constuctor
    private Maze maze;

    // Size of nodes of screen, in user space coordinates
    private final int nodeSize = 20;

    public MazeDraw(Maze mz) {
        maze = mz;
    }

    public Maze getMaze(){
        return maze;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast the standard Graphics object to Graphics2D
        Graphics2D g2d = (Graphics2D) g;

        // Enable anti-aliasing for smoother shapes and text
        g2d.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Loop through list of arcs. We presume these are accessible in some way through the maze object.
        for (Arc arc : maze.arcs) {
            int x0 = arc.getFirstNode().getxVal();
            int y0 = arc.getFirstNode().getyVal();
            int x1 = arc.getSecondNode().getxVal();
            int y1 = arc.getSecondNode().getyVal();
            drawArc(g2d, x0, y0, x1, y1);
        }

        // Loop through list of nodes, draw all nodes
        // The Color class has many predefined colors like Color.GREEN, Color.BLUE, Color.RED, etc.
        for (Node node : maze.nodes) {
            int xCoordinate = node.getxVal();
            int yCoordinate = node.getyVal();
            Color color = getNodeColor(node); //not visited color
            drawCircleNode(g2d, xCoordinate, yCoordinate, color);

            if (node.getType() == NodeType.START) {
                g2d.setColor(Color.RED);
            } else if (node.getType() == NodeType.END) {
                g2d.setColor(Color.BLUE);
            } else if (node.getNodeState() == Node.NodeState.VISITED) {
                color = Color.GREEN;
            /* re-open if you want to use these states later
            } else if(node.getNodeState() == Node.NodeState.INELIGIBLE) {
                color = Color.GRAY;
            } else if(node.getNodeState() == Node.NodeState.ELIGIBLE) {
                color = Color.PINK;
            }
            */
                drawCircleNode(g2d, xCoordinate, yCoordinate, color);
            }
        }
    }

    // Currently we are not using this routine; suppress the warning to that effect.
    /* @SuppressWarnings
    private void drawSquareNode(Graphics2D g2d, int xcoord, int ycoord, Color color) {
        Rectangle2D rect = new Rectangle2D.Double(xcoord, ycoord, nodeSize, nodeSize);
        g2d.setColor(color);
        g2d.fill(rect);
    } */

    private void drawCircleNode(Graphics2D g2d, int xcoord, int ycoord, Color color) {
        Ellipse2D ellipse = new Ellipse2D.Double(xcoord, ycoord, nodeSize, nodeSize);
        g2d.setColor(color);
        g2d.fill(ellipse);
    }

    private void drawArc(Graphics2D g2d, int x0, int y0, int x1, int y1) {
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(2.0f));
        // Line endpoints offset by half the size value so they land in centers of nodes
        g2d.draw(new Line2D.Double(x0 + nodeSize / 2, y0 + nodeSize / 2, x1 + nodeSize / 2, y1 + nodeSize / 2));
    }
    
    public static Color getNodeColor(Node node) {
        if (node.getType() == NodeType.START) {
            return Color.RED;
        } else if (node.getType() == NodeType.END) {
            return Color.BLUE;
        } else if (node.getNodeState() == Node.NodeState.VISITED) {
            return Color.GREEN;
        } else {
            return Color.BLACK;
        }
    }
}
