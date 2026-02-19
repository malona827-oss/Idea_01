package Lesson04;

import java.util.Arrays;

public class Main03 {
    public static void main(String[] args) {
        //        Создание массива целых чисел с размером 5
//        Создаём переменную типа int[], при этом квадратные скобки указывают на то, что
//        эта переменная будет содержать именно массив, а не одно значение
//        Название переменной должно быть осмысленным
//        Создаём сам массив при помощи ключевого слова new, указывая его размер
//        Этот массив и присваивается переменной numbers
//        Теперь массив будет иметь неизменяемый размер 5, а работать с ним мы можем
//        обращаясь к названию переменной и указываю определённую ячейку

        int[] numbers = new int[5];
        numbers[2] = 20;
        System.out.println("Значение 3-й ячейки " + numbers[2]);

//        Если мы создаём пустой массив, то его ячейки уже будут
//        предзаполнены значениями в зависимости от типа данных
//        в ячейках массива
//        Для int[] - это нули  - {0, 0, 0, 0, 0}
//        Для boolean[] - это false - {false, false, false}
//        Для String[] - это - {null, null}

        System.out.println(numbers[1]);


        boolean[] booleans = new boolean [3];
        System.out.println(booleans[0]);

        String[] worlds = new String[2];
        System.out.println(worlds[1]);

//        ! Нельзя обращаться к элементу с индексом,которого в данном массиве нет. Будет ошибка
//        System.out.println(numbers[5]);

//        Чтобы отобразить массив в консоли нужно преобразовать его в строку
//        В Java есть встроенный метод, который позволяет это сделать

        String arrayAsString = Arrays.toString(numbers);
        System.out.println(arrayAsString);
    }
}
