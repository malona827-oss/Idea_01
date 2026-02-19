package Lesson06.task03;

public class Main {
    public static void main(String[] args) {
//        Создайте два обекта собак с характеристиками
//        Dog() - вызов конструктора (пустого)
//        Так как мы создали конструктор с параметрами, то пустой уже
//        автоматичесик не создаеться и мы не можем здесь вызвать его без параметр
//       Dog dog1 = new Dog();
//       dog1.breed = "Овчарка";
//       dog1.age = 3;
//       dog1.weight = 24;

        Dog dog1 = new Dog("Овчарка", 3,24);

        Dog dog2 = new Dog();
        dog2.breed = "Мастиф";
        dog2.age = 6;
        dog2.weight = 39.3;



    }
}
