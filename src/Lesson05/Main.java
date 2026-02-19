package Lesson05;

public class Main {
    public static void main(String[] args) {
        String[] products = {"Apple", "Bread", "Milk", "Banana"};
        int [] numbers = {1,3,4,9};
        double[] dubNumbers = {3.3, 1.2, 7.9};

        for (int i = 0; i < products.length; i++) {
            System.out.println(i + 1 + ". " + products[i]);
        }
        System.out.println();
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(i + 1 + ". " + numbers[i]);
        }
        System.out.println();
        for (int i = 0; i < dubNumbers.length; i++) {
            System.out.println(i + 1 + ". " + dubNumbers[i]);

            //        Этот подход является негибким, поэтому необходимо применить функцию (метод)
//        См. пример в след. классе
        }
    }
}
