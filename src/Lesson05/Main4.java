package Lesson05;

public class Main4 {
    public static void main(String[] args) {
//       Задача: написать метод, который принимает два числа
//        если первое число больше второго, тогда возвращать результат "Победа"
//        в обратном случае возвращать "Проигрыш"
        System.out.println(checkWin(4, 6));
        System.out.println(checkWin(14, 6));

    }
    public static String checkWin(int num1, int num2) {
        if (num1 > num2) {
            return "Победа";
        } else {
            return "Проигрыш";
        }

    }
}
