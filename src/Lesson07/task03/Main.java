package Lesson07.task03;

public class Main {
    public static void main(String[] args) {
        /*
При создании класса Student нам пришлось поторять методы и поля, которые
есть в классе Human. Таким образом это не было гибко. Так как класс Student
должен получить свойства и методы Human, а дополнительные свойства и методы класса
Student классу Human не нужны, тогда можно сделать вывод, что Student должен наследовать
от Human
 */
        Human human = new Human();

        Student student = new Student();

        human.run();
        human.sleep();

        System.out.println();

        student.run();
        student.sleep();
        student.study();

    }
}
