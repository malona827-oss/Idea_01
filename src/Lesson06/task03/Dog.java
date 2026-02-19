package Lesson06.task03;

public class Dog {
    String breed;
    int age;
    double weight;

//  Здесь мы сгенирировали конструктор с 3-я параметрами
//  В примере с классом Cat мы констуктор не создавали. Если в классе
//  не создавать конструктор, тогда он создаеться по умолчанию и является пустым
//  Пустой конструктор = это метод без параметров. А значит в процессе создания обьекта
//  (вызщв конструктора) мы не сможем передать значение характеристик
    public Dog(String breed, int age, double weight) {
       this.breed = breed;
       this.age = age;
       this.weight = weight;
    }
    //   В классах можно создавать несколько констукторов
    public Dog() {
    }

    public Dog(String breed, int age) {
        this.breed = breed;
        this.age = age;
    }
}
