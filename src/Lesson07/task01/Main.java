package Lesson07.task01;

import Consultation01.Task01.Teacher;

public class Main {
    public static void main(String[] args) {
        Person person = new Person(1231, "Alona", 25);
        person.age = 26;
        System.out.println("Данные пользователя: "  + person.id + " " + person.name + " " + person.age );

        person.age = 26;
        System.out.println("Мой возрaст: " + person.age);

        person.greet();
    }
}
