package Lesson07.task02;

import Lesson07.task01.Person;

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person(234,"Tom", 32);

        person1.setAge(35);
        System.out.println(person1.getAge());

        person1.setName("Tomas");
        System.out.println(person1.getName());

//        Изменить и вывести на экран id
//        Мы сделали поле id приватным и не создавали сеттер, поэтому изменить
//        поле id невозможно

//        person1.setId(2222);
//        person1.id = 1233;

        System.out.println(person1.getId);

        Person person2 = new Person(-212, "", 202);
        System.out.println("Данные пользователя: " + person2.getId() + ", "
                + person2.getName() + ", " + person2.getAge());
    }

}
