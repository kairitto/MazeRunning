import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class MazeFilesReaderTest {

    @Test
    public void testMissingFile() {
        String missingFile = "these_are_not_the_files_you_are_looking_for.txt";
        int lines = MazeFilesReader.countTxtLines(missingFile);
        assertEquals(0, lines);

        Node[] nodes = MazeFilesReader.readNodes(missingFile);
        assertEquals(0, nodes.length);

        Arc[] arcs = MazeFilesReader.readArcs(missingFile, nodes);
        assertEquals(0, arcs.length);
    }

    @Test
    void testLineCounting() {
        File file = new File("line_testing.txt");
        try {

            FileWriter lineWriter = new FileWriter(file);
            lineWriter.write("1\n2\n3\n");
            lineWriter.close();

            int count = MazeFilesReader.countTxtLines(file.getPath());

            assertEquals(3, count);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @Test
    void testNodeRead() {
        try {
            File file = new File("node_testing.txt");
            FileWriter nodeWriter = new FileWriter(file);
            nodeWriter.write("1,2,3,START\n");
            nodeWriter.write("2,4,5\n");
            nodeWriter.write("3,6,I'm broken!\n");
            nodeWriter.write("4,7,8,END\n");
            nodeWriter.close();

            Node[] nodes = MazeFilesReader.readNodes(file.getPath());

            assertEquals(4, nodes.length);
            assertEquals(1, nodes[0].getId());
            assertEquals(MazeFilesReader.NodeType.START, nodes[0].getType());
            assertEquals(2, nodes[1].getId());
            assertEquals(MazeFilesReader.NodeType.REGULAR, nodes[1].getType());
            assertEquals(4, nodes[2].getId());
            assertEquals(MazeFilesReader.NodeType.END, nodes[2].getType());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testArcRead(){
        try {
            File file = new File("arc_testing.txt");
            FileWriter arcWriter = new FileWriter(file);
            arcWriter.write("1,2,1.0\n");
            arcWriter.write("2,3,1.0\n");
            arcWriter.write("3,4,1.0\n");
            arcWriter.close();

            Node [] nodes = {
                    new Node (1, 0, 1, MazeFilesReader.NodeType.START),
                    new Node (2, 1, 2, MazeFilesReader.NodeType.REGULAR),
                    new Node (3, 2, 3, MazeFilesReader.NodeType.REGULAR),
                    new Node (4, 3, 0, MazeFilesReader.NodeType.END)
            };

            Arc[] arcs = MazeFilesReader.readArcs(file.getPath(), nodes); // something for nodes array? );

            assertEquals(3, arcs.length);

            assertEquals(1, arcs[0].getFirstNode().getId());
            assertEquals(2, arcs[0].getSecondNode().getId());

            assertEquals(2, arcs[1].getFirstNode().getId());
            assertEquals(3, arcs[1].getSecondNode().getId());

            assertEquals(3, arcs[2].getFirstNode().getId());
            assertEquals(4, arcs[2].getSecondNode().getId());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
