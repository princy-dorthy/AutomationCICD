package utility;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class DataReader {

    // This method reads JSON test data and converts it into List of HashMaps
    public List<HashMap<String,String>> getJsonDataToMap(String jsonpath) throws IOException {

        // This method reads a JSON file and converts it into a List of HashMaps
        // Each HashMap = one complete set of test data

            // 1️ Read the JSON file and convert it into a plain text String
            // Reason: ObjectMapper can only convert text → Java objects
            String jsonContent = FileUtils.readFileToString(new File(jsonpath), StandardCharsets.UTF_8);

            // 2️ Create ObjectMapper
            // Reason: This class helps convert JSON text into Java objects
            ObjectMapper mapper = new ObjectMapper();

            // 3️ Convert the JSON text into List<HashMap>
            // Reason: Our test data file contains multiple sets of test data
            // Example:
            // [
            //   {"email":"abc@gmail.com", "password":"123", "product":"IPHONE"},
            //   {"email":"xyz@gmail.com", "password":"456", "product":"ADIDAS"}
            // ]
            //
            // So we convert it into:
            // List<HashMap<String, String>>
            List<HashMap<String,String>> data =
                    mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});

            // 4️ Return the final test data to the caller (DataProvider)
            return data;

    }
}