package lesson_05;

public class Main2 {
    public static void main(String[] args) {
        String[] products = {"Apple", "Bread", "Milk", "Banana"};
        String[] colors = {"red", "black", "white"};
        int[] numbers = {1, 3, 4, 9};
        double[] dubNumbers = {3.3, 1.2, 7.9};

        printArray(products);
        printArray(colors);
//
//        //        Так как при создании метода printArray мы указали, что метод принимает массив строк,
//        то мы уже не можем передавать в него массив других типов. Можно решить эту проблему перегрузкой
//        метода
//       printArray(numbers);
        printArray(numbers);
        printArray(dubNumbers);
//
    }

    public static void  printArray (String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(i + 1 + ". " + array[i]);
        }

        System.out.println();
    }

    public static void  printArray (int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(i + 1 + ". " + array[i]);
        }

        System.out.println();
    }
    public static void  printArray (double[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(i + 1 + ". " + array[i]);
        }

        System.out.println();
    }
}
//public static void main(String[] args) {
//    String[] products = {"Apple", "Bread", "Milk", "Banana"};
//    String[] colors = {"red", "black", "white"};
//    int[] numbers = {1, 3, 4, 9};
//    double[] dubNumbers = {3.3, 1.2, 7.9};
//
//    printArray(products);
//    printArray(colors);
//}
//
//public static void  printArray (String[] array) {
//    for (int i = 0; i < array.length; i++) {
//        System.out.println(i + 1 + ". " + array[i]);
//    }
//
//    System.out.println();
//}

