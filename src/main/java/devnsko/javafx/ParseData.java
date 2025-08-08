package devnsko.javafx;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ParseData {
    public static List<RowData> parseRowData(String filename) {
        List<RowData> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            ArrayList<SignalEnum> signalLocations = new ArrayList<>();
            if ((line = reader.readLine()) != null) {
                String[] headerParts = line.split(",");
                // Skip the first header (assumed to be ID)
                for (int i = 1; i < headerParts.length; i++) {
                    String part = headerParts[i];
                    try {
                        signalLocations.add(SignalEnum.valueOf(part.trim()));
                    } catch (IllegalArgumentException e) {
                        System.err.println("Unknown signal: " + part);
                    }
                }
            }
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                long id = parts[0].length() > 0 ? Long.parseLong(parts[0]) : 0;
                RowData row = new RowData(id);
                for (int i = 0; i < parts.length - 1; i++) {
                    if (i < signalLocations.size()) {
                        SignalEnum signal = signalLocations.get(i);
                        String value = parts[i+1].trim();
                        row.addData(signal, value);
                    }
                }
                // System.out.println("Processing signal: " + row.signalLocations + " with value: " + row.signalValues + " for ID: " + id);
                rows.add(row);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rows;

        // String[] parts = line.split(",");
        // long id = parts[0].length() > 0 ? Long.parseLong(parts[0]) : 0;


    }
}
