package Lesson03;

import java.util.Scanner;

public class Task05 {
    public static void main(String[] args) {
//        Напишите программу, которая выводит в консоль день недели на английском я зыке,
//        в зависимости от введённого числа (от 1 до 7).
//        При вводе значения вне диапазона 1-7 покажите пользователю соответствующее сообщение
//        Задачу необходимо решить двумя способами
//        1 - if   else if   else

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число от 1 до 7: ");
        int day = scanner.nextInt();

        if (day == 1){
            System.out.println("Monday");
        } else if (day == 2) {
            System.out.println("Tuesday");
        } else if (day == 3) {
            System.out.println("Wednesday");
        } else if (day ==4) {
            System.out.println("Thursday");
        } else if (day == 5){
            System.out.println("Friday");
        } else if (day == 6) {
            System.out.println("Saturday");
        } else if (day == 7){
            System.out.println("Sanday");
        }else {
            System.out.println("Invalid number");
        }
    }
}
