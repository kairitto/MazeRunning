//
// CMSC 131 Maze Project
// These sample files illustrate drawing of the maze.
// They presume you have a class Maze which stores the maze,
// and through which its node and arc data, as well as solution data,
// can be accessed.

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App
{
    public static void main( String[] args )
    {
        Maze maze;
        
        // read and store the maze
        
        // solve the maze
        
        // draw to screen window
        drawMaze( "Sample Maze", maze );
    }
    
    // Draw maze to window on screen.
    // Must be called from main(); cannot be called from unit tests.
    // This function call makes a drawing window and uses the MazeDraw object to render it.
    // Requires imports: SwingUtilities, JFrame
    public static void drawMaze( String windowTitle, Maze maze ) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame( windowTitle );
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MazeDraw( maze ));
            
            // coordinate system starts at upper left corner
            frame.setSize(600, 450);
            frame.setLocationRelativeTo(null); // Center on screen
            frame.setVisible(true);
        });
    }
}
