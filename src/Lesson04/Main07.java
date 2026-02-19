package Lesson04;

public class Main07 {
    public static void main(String[] args) {
//        Задача: вывести на экран все элементы списка продуктов.
//        c нумерацией по порядку

        String [] fruits = {"Banana", "Apples", "Bluebery"};
        for (int i = 0; i < fruits.length; i++) {
            System.out.println(i + 1 + ". " + fruits[i]);
        }



    }
}
