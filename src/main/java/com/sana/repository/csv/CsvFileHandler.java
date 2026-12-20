
package com.sana.repository.csv;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvFileHandler {

    public static List<String[]> read(FileReader fileReader) {
        try (CSVReader reader = new CSVReader(fileReader)) {
            return reader.readAll();
        } catch (Exception e) {
            throw new RuntimeException("Could not read CSV file.", e);
        }
    }

    public static void write(
            FileWriter fileWriter,
            List<String[]> data) {

        try (CSVWriter writer = new CSVWriter(fileWriter)) {
            writer.writeAll(data);
        } catch (IOException e) {
            throw new RuntimeException("Could not write CSV file.", e);
        }
    }
}
