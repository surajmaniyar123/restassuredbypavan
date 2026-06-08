package utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class DataProviders {

@DataProvider                                           // TestNG DataProvider annotation
public Object[][] jsonDataProvider() throws IOException { 
    String filePath = ".\\testdata\\product.json";     // Path to JSON file

    ObjectMapper objectMapper = new ObjectMapper();    // Create Jackson ObjectMapper
    List<Map<String, String>> dataList =               // Read JSON into a List of Maps
        objectMapper.readValue(
            new File(filePath),
            new TypeReference<List<Map<String, String>>>() {}
        );

    Object[][] dataArray = new Object[dataList.size()][];  // Convert List to Object[][]
    for (int i = 0; i < dataList.size(); i++) {           // Loop through list
        dataArray[i] = new Object[] { dataList.get(i) };  // Wrap each Map in an Object array
    }

    return dataArray;                                    // Return Object[][] for TestNG
}

@DataProvider                                           // TestNG DataProvider for CSV
public Object[][] csvDataProvider() throws IOException {
    String filePath = ".\\testdata\\product.csv";       // Path to CSV file

    List<String[]> dataList = new ArrayList<>();        // List to hold CSV rows
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) { 
        br.readLine();                                  // Skip header line

        String line;
        while ((line = br.readLine()) != null) {        // Read each line
            String[] data = line.split(",");            // Split CSV line by comma
            dataList.add(data);                         // Add to list
        }
    }

    Object[][] dataArray = new Object[dataList.size()][]; // Convert List<String[]> to Object[][]
    for (int i = 0; i < dataList.size(); i++) {         // Loop through list
        dataArray[i] = dataList.get(i);                // Assign row to Object[][]
    }

    return dataArray;                                   // Return for TestNG tests
}

}
