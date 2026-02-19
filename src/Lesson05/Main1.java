package Lesson05;

public class Main1 {
    public static void main(String[] args) {
        String[] products = {"Apple", "Bread", "Milk", "Banana"};
        String[] colors = {"red", "black", "white"};

//         Пример с передачей разных типов см. в следующем классе
//        int [] numbers = {1,3,4,9};
//        double[] dubNumbers = {3.3, 1.2, 7.9};
        printArray (products);
        printArray (colors);


//    void - ключевое слово, которое означает, что наш метод ничего не возвращает,
//    а если метод возвращает какое-то значение, тогда вместо void будет тип возвращаемого значения
//    В методы Java параметры передаются в круглых скобках (если несколько, то через запятую), но
//    мы обязательно должны все параметры типизировать
    }
    public static void printArray ( String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(i + 1 + ". " + array[i]);
        }

        System.out.println();
    }
}
