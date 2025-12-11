package com.airtribe.meditrack.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class CSVUtil {

    /**
     * Generic CSV reader.
     *
     * @param path   path to CSV file
     * @param mapper function that converts a CSV line to an object of type T
     * @param <T>    type of object
     * @return list of objects
     */
    public static <T> List<T> readCsv(String path, Function<String, T> mapper) {
        List<T> list = new ArrayList<>();

        File file = new File(path);
        if (!file.exists()) {
            System.out.println("CSV file not found: " + path);
            return list; // return empty list if file missing
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    list.add(mapper.apply(line));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Generic CSV writer.
     *
     * @param path      path to CSV file
     * @param data      list of objects to write
     * @param converter function that converts an object to a CSV line
     * @param <T>       type of object
     */
    public static <T> void writeCsv(String path, List<T> data, Function<T, String> converter) {
        File file = new File(path);
        try {
            file.getParentFile().mkdirs(); // ensure folder exists
        } catch (Exception ignored) {}

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (T obj : data) {
                bw.write(converter.apply(obj));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
