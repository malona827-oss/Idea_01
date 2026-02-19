package Lesson06.task04;

public class Main {
    public static void main(String[] args) {
        Parrot parrot = new Parrot("Красный", 15);

//   Приватные поля ограниченные в доступе - мы неможем к ним обратиться или изменить
//        parrot.color = "Синий";
//        System.out.println(parrot.words);
        parrot.setWords(20);
        System.out.println(parrot.getWords());
    }
}
