package Lesson04;

import java.util.Arrays;

public class Main04 {
    public static void main(String[] args) {
        String[] words = {"Hello", "I", "study", "Python"};
        System.out.println(words[0]);
        System.out.println(Arrays.toString(words));
//        ИЗменить 4-й элемент на "Java"
        words[3] = "Java";
        System.out.println(Arrays.toString(words));

//        Длинна массива (свойство Length)
        int arrayLength = words.length;
        System.out.println(arrayLength);

    }
}
