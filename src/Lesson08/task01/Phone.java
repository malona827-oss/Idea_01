package Lesson08.task01;

public class Phone {
    private String brand;

    public Phone(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void call() {
        System.out.println("Звонок с " + brand);
    }
}
