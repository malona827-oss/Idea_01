package Lesson08.task01;

/*
Слово final запрещает наследование, это значит, что ни один класс не
может наследовать от SmartPhone
 */

public final class Main {
    public static void main(String[] args) {
        SmartPhone myPhone = new SmartPhone("Apple", 48);

        myPhone.call();
        myPhone.setBrand("Huawei");
        System.out.println();
    }
}
