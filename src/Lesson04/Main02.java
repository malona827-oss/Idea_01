package Lesson04;
//        Задача: необходимо написать программу, которая выполняет обратный отсчёт
//        от 5 до 0 и после того, как время истекло выводит сообщение "Запуск выполнен"
//        Примечание: наравне с инкрементом можно использовать оператор декремент (--)
public class Main02 {
    public static void main(String[] args) {
       int count = 5;
       while (count >= 0){
           System.out.println(count--);
       }
        System.out.println("Запуск выполнен");
    }
}




