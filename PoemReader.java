import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PoemReader {

    public static void main(String[] args) {

        List<Poem> poems = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("poem2.txt"))) {
            String poemName;
            
            while ((poemName = reader.readLine()) != null) {
                String poetName = reader.readLine();
                
                if (poetName == null) {
                    System.err.println("Warning: Skipping last line as it does not have a matching poet name.");
                    break;
                }
                
                poems.add(new Poem(poemName, poetName));
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());
        }

        for (Poem poem : poems) {
            System.out.println(poem);
        }
    }
}