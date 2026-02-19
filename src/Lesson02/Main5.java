package Lesson02;

public class Main5 {
    public static void main(String[] args) {
        //Операторы сравнения
//        > < >= <= == !=
        boolean result = 7 > 10; //
        System.out.println(result);

        System.out.println(6 <= 0);

        int a = 5;
        int b = 10;

        System.out.println(a == b);
        System.out.println(a != b);

//        Логические операторы
//        && (И)    || (ИЛИ)   ! (НЕ)

        boolean morning = false;
        boolean evening = true;
        boolean summer = false;
        boolean winter = true;

        System.out.println();

        boolean logicResult = winter && evening;
        System.out.println(logicResult );

        System.out.println(summer || morning);

        System.out.println(!evening);

        System.out.println(summer && evening || winter && morning);
        //        (false && true) || (true && false) -> false || false -> false
//        false && true || true && false -> false || true && false -> true && false -> false

    }
}
