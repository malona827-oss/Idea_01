package Lesson01;

public class Main2 {
    public static void main(String[] args) {
        int x = 13;
        int y = 3;
        System.out.print(x + y);


        //        Если оба числа используемых в выражении имеют тип int, а
//        мы хотим получить дробное значение, как результат, тогда
//        мы должны одно из чисел преобразовать в вещественное число

        int a = x / y;
        System.out.println(a);

//        double b = x / y;
        double b = x / (double) y;
        System.out.println(b);



    }
}
