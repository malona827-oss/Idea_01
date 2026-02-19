package Lesson03;

import java.util.Scanner;

public class Task04 {
    public static void main(String[] args) {
//        Напишите программу, которая выводит в консоль день недели на английском я зыке,
//        в зависимости от введённого числа (от 1 до 7).
//        При вводе значения вне диапазона 1-7 покажите пользователю соответствующее сообщение
//        Задачу необходимо решить двумя способами
//        1 - if   else if   else
//        2 - switch case

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число от 1 до 7: ");
        int day = scanner.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid number");
        }
    }
}
