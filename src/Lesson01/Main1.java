package Lesson01;

public class Main1 {
    public static void main(String[] args) {
        // Команда System.out.println - выводит информацию отдельно в каждую строку
        System.out.println("One");
        System.out.println("Two");
        // Команда System.out.print - выводит информацию без переноса на отдельную строку
        System.out.print("One");
        System.out.print("Two");

        // Создание переменных
        // При создании переменных мы указываем их тип перед названием.
        // При дальнейшем использовании, уже созданных переменных, тип
        // уже указывать не нужно
        System.out.println();
        int x = 9;
        //        x = 3.1;
        //        В переменной могут лежать только значения того типа, который мы
        //        указали при создании. Иначе будет ошибка
        System.out.println(x);
        x = 5;
        System.out.println();
    }
}
