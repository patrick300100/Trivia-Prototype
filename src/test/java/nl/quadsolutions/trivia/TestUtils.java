package nl.quadsolutions.trivia;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class TestUtils {
    /**
     * Reads a JSON file from the "src/test/resources" directory.
     *
     * @param fileName the name of the file and the extension
     * @return the content of the file as a String
     */
    public static String readJSONFromFile(String fileName) {
        String content = null;

        try {
            content = FileUtils.readFileToString(new File("src/test/resources/" + fileName), StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return content;
    }
}
