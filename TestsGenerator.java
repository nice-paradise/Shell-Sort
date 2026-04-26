package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class TestsGenerator { // Генерирует tests.txt со всеми рандомными наборами данных.
    private static final Random RANDOM = new Random(47);
    public static void generate(int[] sizes, String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            for (int size : sizes) {
                writer.write("#random_" + size + "\n"); //метка набора
                writer.write(generateRandom(size) + "\n"); //сами числа
            }
        }
        System.out.println("Файл " + filename + " создан (" + sizes.length + " тестов)");
    }

    private static String generateRandom(int size) { //Создаёт строку из случайных чисел через пробел
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(RANDOM.nextInt(size * 10)).append(" "); //числа от 0 до size*10
        }
        return sb.toString().trim();
    }
}











