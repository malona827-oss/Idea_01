package Lesson08.task01;

public class SmartPhone extends Phone {
    private int cameraMegapixel;

    public SmartPhone(String brand, int cameraMegapixel) {
        super(brand);
        this.cameraMegapixel = cameraMegapixel;
    }
//        Так как у нас есть свойство, которое наследуется у родителя, то
//        мы должны сначала вызвать конструктор родителя, чтобы это свойство
//        передавать при вызове конструктора SmartPhone
    @Override
    public void call() {
        System.out.println("Запускаю видеозвонок на " + getBrand());
}
}

