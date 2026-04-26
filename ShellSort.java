package org.example;

public class ShellSort {

    private long iterations; //счётчик сравнений
    private long timeNanos; //время выполнения в наносекундах

    // Классическая
    public int[] sortClassic(int[] array) {
        int[] arr = array.clone();  //копия массивв
        iterations = 0;
        long start = System.nanoTime(); //начало замера

        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {     //уменьшаем gap в два раза
            for (int i = gap; i < n; i++) {           //сортировка вставками с шагом gap
                int temp = arr[i];
                int j;
                for (j = i; j >= gap; j -= gap) {
                    iterations++;
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
            }
        }

        timeNanos = System.nanoTime() - start;
        return arr;
    }

    // Кнут
    public int[] sortKnuth(int[] array) {
        int[] arr = array.clone();
        iterations = 0;
        long start = System.nanoTime();

        int n = arr.length;
        int gap = 1;
        while (gap <= n / 3) {  //Вычисляем максимальный gap (не больше n/3)
            gap = 3 * gap + 1;
        }

        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap; j -= gap) {
                    iterations++;
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
            }
            gap = (gap - 1) / 3;
        }

        timeNanos = System.nanoTime() - start;
        return arr;
    }

    public long getIterations() {
        return iterations;
    }

    public double getTimeMs() {
        return timeNanos / 1_000_000.0; //превращяем в миллисекунды 
    }
}
