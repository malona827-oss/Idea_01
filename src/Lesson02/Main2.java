package Lesson02;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
    /*
    Чтобы читать данные с консоли, нужно создать объект,
    который умеет это делать. Этот объект типа Scanner
    Объекты в Java создаются при помощи ключевого слова new
     */
//        import java.util.Scanner;

        Scanner scanner = new Scanner(System.in);
        /*
    Для считывания строк с консоли у сканнера есть метод nextLine()
    Здесь мы обращаемся к объекту сканнера, вызываем у него метод nextLine(),
    при помощи которого он считывает строку с консоли и эта строка
    присваивается в переменную text
     */

//        String text =  scanner.nextLine();
//        System.out.println("Вы ввели - " + text);
//
//        int number = scanner.nextInt();
//        System.out.println("Вы ввели - " + number);

        //        При вводе вещественно числа в консоли может появиться ошибка
        //        тогда нужно попробовать вводить дробную часть через запятую
        //        (зависит от настроек)

        System.out.println("Введите цену товара: ");
        double price = scanner.nextDouble();
        System.out.println("Вы ввели цену - " + price);
    }
}
