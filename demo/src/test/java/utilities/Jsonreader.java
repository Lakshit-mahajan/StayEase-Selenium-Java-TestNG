package utilities;
import java.io.File;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Jsonreader {

    public static JsonNode readJson(String fileName) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        JsonNode data = mapper.readTree(
            new File(fileName)
        );

        return data;
    }
}