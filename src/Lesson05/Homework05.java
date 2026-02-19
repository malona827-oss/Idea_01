package Lesson05;

//🧩 Методы: расчёт стоимости / Methods: Fruit Cost
//💡 Контекст
//Бананы стоят 11 у.е., яблоки - 8 у.е. Вам нужно купить два килограмма бананов и три килограмма яблок.
// Сохраните все эти данные в переменных. Напишите программу, которая выводит на экран фразу
// "Для покупки Х килограммов бананов и Х килограммов яблок мне нужно Х у.е." В местах,
// где Х - нужно воспользоваться переменными. Напишите отдельный метод, который считает и возвращает
// стоимость продукта и воспользуйтесь им два раза для расчёта стоимости яблок и бананов.
//
//🔹 Задание
//Напишите int cost(int price,int kg).
//Используйте метод дважды для яблок и бананов.
//Выведите итог в формате шаблона, указанного в задаче.
//🧠 Что должно получиться
//Итог равен сумме двух вызовов cost.

public class Homework05 {
    public static void main(String[] args) {
        int priceBanana = 11;
        int priceApple = 8;

        int kgBanana = 2;
        int kgApple = 3;

        int costBanana = cost(priceBanana, kgBanana);
        int costApple = cost(priceApple, kgApple);

        int total = costBanana + costApple;

        System.out.println("Итого общая суммя: " + total);

    }
    public static int cost(int price,int kg) {
        return price * kg;
    }
}
