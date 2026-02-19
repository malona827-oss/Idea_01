package Lesson04;

public class Main06 {
    public static void main(String[] args) {
        int[] numbers = {2, -6, 4, 0, 5, 10, 0, -3, 2};
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
        System.out.println();

        for (int num : numbers) {
            System.out.println(num);
        }
    }
}
