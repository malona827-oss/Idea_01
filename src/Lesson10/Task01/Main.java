package Lesson10.Task01;

//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//      /*
//Задача: создать массив, количество элементов которого неизвестно. Значение
//мы должны получить от пользователя. Заполнить данный массив объектами (Cat, Dog, Tiger)
//Данные каждого объекта (тип и имя) заполняет пользователь
// */
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Введите размер массива: ");
//        int arraySize = scanner.nextInt();
//        LandAnimal[] landAnimals = new LandAnimal[arraySize];
//
//        fillArray(LandAnimal);
//
//        for (int i = 0; i < arraySize; i++){
//            System.out.println(landAnimals[i].getName());
//        }
//
//
//    // 2. Создаём метод, который может создать объект определённого типа (Cat, Dog, Tiger)
//    // в зависимости от переданных параметров
//
//    public static LandAnimal createAnimal(String type, String name) {
//
//        switch (type){
//            case "cat" :
//                return new Cat(name);
//                break;
//
//            case "dog" :
//                return new Dog(name);
//            break;
//            case "tiger" :
//                return new Tiger(name);
//            break;
//                return null;
//        }
//        }
//    }
//    // 3. Создание метода для заполнения массива данными. Для этого мы будем передавать
//// количество элементов массива и переменную, которая содержит массив в качестве параметров
//    public static void fillArray(int length, LandAnimal[] array) {
//        Scanner scanner = new Scanner(System.in);
//        for(int i = 0; i < array.length; i++) {
//            System.out.println("Введите тип ( cat, dog или tiger");
//            String type = scanner.nextLine();
//
//            array[i] = createAnimal(type, name)
//        }
//    }
//}
