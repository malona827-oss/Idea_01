package Lesson07.task02;

public class Person {
    private int id;
    private String name;
    private int age;

    public Person(int id, String name, int age) {
        if (id < 0 || name.equals("") || age < 0 || age > 200) {
            System.out.println("неккоректные данные");
        } else {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }
//    Генерируем геттеры для всех приватных полей, кроме id, так как это уникальный идетификатор
//    и обычно он присваивается при создании и затем остаётся постоянным

//    public int getId() {
//        if (id < 0){
//            System.out.println("id не может быть отрицательным");
//        } else {
//        this.id = id;
//    }

    public String getName(String name) {
        if (name.equals(" ")) {
            System.out.println("Имя не может быть пустым");
        } else {
            this.name = name;
        }
    }

    public int getAge(int age) {
        if (age < 0) {
            System.out.println("Возраст не может быть меньше нуля");
        } else if (age > 200) {
            System.out.println("Возраст не может быть больше 200");
        } else {
            this.age = age;
        }


        //    Генерируем сетттеры для всех приватных полей
//
//
//        public void setId(int id){
//            this.id = id;
//        }
//
//        public void setName(String name){
//            this.name = name;
//        }
//
//        public void setAge(int age){
//            this.age = age;
//        }
//
//        public void greet() {
//            System.out.println("Привет, меня зовут - " + name);
//        }
//    }
//}