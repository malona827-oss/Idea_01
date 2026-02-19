package Lesson04;

public class Main01 {
    public static void main(String[] args) {
        //        Задача: вывести на экран числа от 0 до 9
        int count = 0;
        while (count <= 9) {
            System.out.println(count);
//          count = count +1
            count += 1;
        }
//            Вариант 2
            count = 0;
            while (count <= 9){
                System.out.println(count);
//          Альтернативная запись count += 1 - оператор ++, который
//          называется инкрементом и увеличивает значение переменной на единицу
//          Запись оператора после названия переменной - называется постфиксной и сначала возвращает
//          значение, а потом его увеличивает
                count ++ ;
        }
        System.out.println();

//            Вариант 3
        count = 0;
        while (count <= 9) {
            System.out.println(++count);
//            Запись инкремента называется префиксной и она сначала увеличивает
//            значение и только потом его возвращает
        }
    }
}
