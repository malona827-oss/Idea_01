package Lesson09;

public class Bird extends Animal implements Flyable{
    public Bird(double weight) {
        super(weight);
    }
    @Override
    public void feed() {
        System.out.println("Птица ест насекомых");
    }

    @Override
    public void takeOff(){
        System.out.println("Птица взлетает");
    }

    @Override
    public void fly(){
        System.out.println("Птица летит");
    }

    @Override
    public void land(){
        System.out.println("Птица приземляется");
    }

}
