package Lesson06.task04;

public class Parrot {
    private String color;
    private int words;

    public Parrot(String color, int words) {
        this.color = color;
        this.words = words;
    }
//    Если мы хотим иметь возможность изменить иди обращатьсчя к значению приватного поля
//    тошда нам нужно создать геттеры(получения значения) и сеттеры(позволяют изменять)

    public int getWords() {
        return words;
    }

    public void setWords(int words) {
        if (words < 0) {
            System.out.println("Значение не должно быть отрицательным");

        } else {
            this.words = words;
        }
    }
}
