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
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        assertEquals(3, MazeFilesReader.countTxtLines(file.getPath()));
        assertEquals(0, MazeFilesReader.countTxtLines("these_are_not_the_files_you_are_looking_for.txt"));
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

    void testArcRead(){}
}
