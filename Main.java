package org.example;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        int[] sizes = new int[50];
        for (int i = 0; i < 50; i++) {  //Готовим 50 размеров от 100 до 9900
            sizes[i] = 100 + i * 200;
        }

        String testFile = "tests.txt";  //Генерация входных данных
        TestsGenerator.generate(sizes, testFile);

        Map<String, int[]> tests = readTests(testFile); //Чтение всех тестов из файла в память

        String metricsFile = "metrics.csv"; //Запуск сортировки и сбор метрик
        ShellSort sorter = new ShellSort();

        try (PrintWriter pw = new PrintWriter(new FileWriter(metricsFile))) {
            pw.println("test_id;size;iterations_classic;time_ms_classic;iterations_knuth;time_ms_knuth"); // Заголовок

            for (String id : tests.keySet()) {
                int[] arr = tests.get(id);
                int size = arr.length;

                sorter.sortClassic(arr);
                long iterC = sorter.getIterations();
                double timeC = sorter.getTimeMs();

                sorter.sortKnuth(arr);
                long iterK = sorter.getIterations();
                double timeK = sorter.getTimeMs();

                pw.printf(Locale.US, "%s;%d;%d;%.4f;%d;%.4f%n", //Запись строки в CSV
                        id, size, iterC, timeC, iterK, timeK);
            }
        }

        System.out.println("Готово: " + metricsFile + " (" + tests.size() + " тестов)");
    }

    private static Map<String, int[]> readTests(String filename) throws IOException { //Читает tests.txt и возвращает Map
        Map<String, int[]> tests = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            String currentId = null;
            StringBuilder currentData = new StringBuilder();

            while ((line = br.readLine()) != null) {
                if (line.startsWith("#")) {
                    if (currentId != null) {
                        tests.put(currentId, parseArray(currentData.toString())); //Встретили новый тест —> сохраняем предыдущий
                    }
                    currentId = line.substring(1);
                    currentData = new StringBuilder();
                } else {
                    currentData.append(line);
                }
            }

            if (currentId != null) {
                tests.put(currentId, parseArray(currentData.toString()));
            }
        }
        return tests;
    }

    private static int[] parseArray(String line) {  //Преобразует строку чисел через пробел в массив int[]
        String[] parts = line.trim().split("\\s+");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }
        return arr;
    }
}