package Lesson06.task02;

public class Main {
    public static void main(String[] args) {
        Cat cat1 = new Cat();

        cat1.color = "Черный";
        cat1.age = 2;
        cat1.weight = 5.5;

        System.out.println("Цвет кота - " + cat1.color);

        Cat cat2 = new Cat();

        cat2.color = "Белый";
        cat2.age = 5;
        cat2.weight = 6.3;

        System.out.println("Цвет второго кота - " + cat2.color);
        System.out.println("Возвраст первого кота - " + cat1.age);

        cat1.sayMeow();
        cat2.sayMeow();

        cat1.play();
        cat2.play();
    }
}
