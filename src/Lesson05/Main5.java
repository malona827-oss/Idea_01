package Lesson05;

public class Main5 {
    public static void main(String[] args) {
//        Задача 1: написать метод, который считает сумму элементов массива
//        Задача 2: написать метод, который считает сумму элементов массива
//        начиная с определённой ячейки
        int[] arr = {1, 2, 3, 4, 5};
        sumArray(arr);
        sumStartIndex(arr, 2);
    }
    public static void sumArray(int[] array) {
            int sum = 0;

            for (int i = 0; i < array.length; i++) {
                sum += array[i];
            }
            System.out.println("Сумма: " + sum);
        }

    public static void sumStartIndex(int[] array, int startIndex ) {
            int sum = 0;
            for (int i = startIndex; i < array.length; i++) {
                sum += array[i];
            }
            System.out.println("Сумма элементов массива начиная с определённой ячейки: " + sum);
    }
    }

