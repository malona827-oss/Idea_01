package Lesson02;

import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //        1 - запросить у пользователя число и затем вывести его на экран
        //        2 - запросить у пользователя строку и затем вывести её в консоль
//
        System.out.println("Введите свой возвраст: ");
        int age = scanner.nextInt();
        System.out.println("Вы ввели - " + age);
        //        При вводе значения для его принятия необходимо нажать Enter
        //        При нажатии для переноса строки в поток попадает символ переноса строки ^
        //        Так как метод nextInt считывает только числа, то он (символ переноса)
        //        остаётся непрочитанным и поэтому дальше он попадает в метод nextLine

        //      Это метод считывает только символ переноса строки, который не видим и следущий
        //      метод nextLine() уже сработает корректно

        scanner.nextLine();

        System.out.println("Введите свое имя: ");
        String name = scanner.nextLine();
        System.out.println("Ваше имя: - " + name);


    }
}
