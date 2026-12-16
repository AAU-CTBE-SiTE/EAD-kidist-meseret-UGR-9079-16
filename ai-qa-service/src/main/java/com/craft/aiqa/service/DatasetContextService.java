
package com.craft.aiqa.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Service
public class DatasetContextService {

    @Value("${app.dataset.path}")
    private String datasetPath;

    public String loadDataset() {

        try {
            List<String> rows = Files.readAllLines(Path.of(datasetPath));

            if (rows.size() <= 1) {
                return "No order records found in the CSV dataset.";
            }

            StringBuilder context = new StringBuilder();

            // Skip the CSV header and read the data rows.
            for (int i = 1; i < rows.size(); i++) {
                context.append(rows.get(i))
                        .append(System.lineSeparator());
            }

            return context.toString();

        } catch (IOException e) {
            throw new RuntimeException(
                    "Could not read the orders CSV dataset: " + datasetPath, e
            );
        }
    }
}
