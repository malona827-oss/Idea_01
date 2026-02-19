package Consultation01;
//Напишите программу, которая создаёт метод analyzeNumber
//Метод должен:
//Определить, является ли число положительным, отрицательным или нулём.
//Определить, является ли число чётным или нечётным.
//Вывести все числа от 1 до введённого числа (если число положительное).
//Если число отрицательное — вывести числа от него до -1.
//В методе main:
//Запросить у пользователя число.
//Вызвать метод analyzeNumber

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число: ");
        int num = scanner.nextInt();

        analyzeNum(num);
    }
    public static void analyzeNum(int num){
        if (num > 0){
            System.out.println("Число положительное");
        } else  if (num < 0){
            System.out.println("Число отрицательтное");
        } else {
            System.out.println("Чтсло ровняеться нулю");
        }

        if (num % 2 == 0) {
            System.out.println("Число четное");
        } else {
            System.out.println("Число нечетное");
        }

        if (num > 0) {
            for (int i = 1; i <= num; i++) {
                System.out.println("Положительных чисел " + i);
            }
            } else if (num < 0) {
                for (int i = num; i <= -1; i++) {
                    System.out.println("Число отрицательное " + i);
                }
            }
    }
}
