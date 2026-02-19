package Lesson09;

public class Tiger extends LandAnimal{


    public Tiger(double weight, int legsCount) {
        super(weight, legsCount);
    }

    @Override
    public void feed() {
        System.out.println("Тигр ест мясо");
    }
}
