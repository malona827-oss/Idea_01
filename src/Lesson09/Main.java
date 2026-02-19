package Lesson09;

public class Main {
    public static void main(String[] args) {
        Fish fish = new Fish(0.8);
        Dog dog = new Dog(20, 4);

        /*
Так как геттеры и сеттеры методы класса, то они как и другие
методы наследуются

Если у наследуемого класса, например, у LandAnimal есть родительский класс
(Animal), тогда дочерние классы LandAnimal (Dog, Cat, Tiger) наследуют по
цепочке все свойства и методы класса Animal
 */

        System.out.println("Вес рыбы:" + fish.getWeight());
        System.out.println("Вес собаки:" + dog.getWeight());
        System.out.println("Количество лап у собаки :" + dog.getLegsCount());

        fish.setWeight(1);
        dog.setWeight(21);

        System.out.println("Вес рыбы:" + fish.getWeight());
        System.out.println("Вес собаки:" + dog.getWeight());

        dog.feed();
        fish.feed();
        /*
        Пример методов реализованных через интерфейс
         */
        Bird bird = new Bird(0.5);
        Airplane plane = new Airplane();

        bird.takeOff();
        bird.fly();
        bird.land();

        plane.takeOff();
        plane.fly();
        plane.land();

//        Попытка создания объекта абстрактного класса
//        Animal animal = new Animal();


        /*
    Объект какого-либо класса мы можем сохранить в переменную,
    которая имеет родительский тип, то есть тип того класса,
    наследником которого является создаваемый объект (Dog)
    т.к. собака является наследником класса Animal,
    то мы можем поместить объект собаки в переменную типа Animal
    Это и есть полиморфизм
     */
        System.out.println();

        Animal animalDog = new Dog(25, 4);
        animalDog.feed();
        System.out.println(animalDog.getWeight());
        /*
    Это преимущество даёт нам возможность создавать массив
    животных и сохранять в нём разных животных (Animal[] ; Dog[])
     */
    Animal [] animals = new Animal[5];
        animals[0] = new Cat(5, 4);
        animals[1] = new Dog(15, 4);
        animals[2] = new Tiger(100, 4);
        animals[3] = new Fish(3);
        animals[4] = new Bird(0.5);
//        Задача: вызвать метод feed для каждого животного
        for (Animal currentObj : animals){
            currentObj.feed();
        }

        /*
        В цикле мы видим проявление полиморфизма
        Мы вызываем один и тот же метод у одной и той же переменной,
        но мы получаем разную реализацию этого метода, в зависимости от
        того, какого типа объект находится в этой переменно
         */

        /*
Полиморфизм возможен с применение интерфейсов
Например, мы можем создать массив летающих объектов
 */
//        Flyable[] flyingThings = new Flyable[2];
//        animals[0] = new Airplane();


    }

}
