package Lesson09;

public class Cat extends LandAnimal{
    public Cat(double weight, int legsCount) {
        super(weight, legsCount);
    }

    @Override
    public void feed() {
        System.out.println("Кот ест мышей");
    }
}
