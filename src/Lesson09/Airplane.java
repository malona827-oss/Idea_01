package Lesson09;

public class Airplane implements Flyable{

    @Override
    public void takeOff(){
        System.out.println("Самолёт взлетает");
    }

    @Override
    public void fly(){
        System.out.println("Самолёт летит");
    }

    @Override
    public void land(){
        System.out.println("Самолёт приземляется");
    }
}
