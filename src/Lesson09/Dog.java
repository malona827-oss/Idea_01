package Lesson09;

public class Dog extends LandAnimal{

    public Dog(double weight, int legsCount) {
        super(weight, legsCount);
    }

    @Override
    public void feed() {
        System.out.println("Собака ест мясо");
    }
}
