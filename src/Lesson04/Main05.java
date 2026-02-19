package Lesson04;

public class Main05 {
    public static void main(String[] args) {
//        for (правляющая переменная; условие цикла; шаг цикла) {
//             тело цикла
//        }
        for (int i = 0; i <= 9; i++) {
            System.out.println(i);
        }

//        Задача: необходимо написать программу, которая выполняет обратный отсчёт
//        от 5 до 0 и после того, как время истекло выводит сообщение "Запуск выполнен"

        for (int i = 5; i >= 0; i--) {
            System.out.println(i);
        }
        System.out.println("Запуск выполнен");



    }
}
