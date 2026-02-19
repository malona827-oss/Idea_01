package Lesson05;

public class Main3 {
    public static void main(String[] args) {
//        Задача: написать метод, который на вход принимает число,
//        если оно чётное, то возвращает это же число увеличенное на единицу
//        А если число нечетное, то возвращаетквадрат этого числа
        int num = incrementOrPow(3);
        System.out.println(num);

        System.out.println(incrementOrPow(16));
    }
    public static int incrementOrPow(int num) {
        if (num % 2 == 0){
            int new_num = num + 1;
            return num + 1;
        } else {
            return num * num;
        }
    }
}
