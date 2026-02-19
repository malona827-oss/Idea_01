package Lesson02;

public class Main6 {
    public static void main(String[] args) {
    /*
    Поблизости есть 2 магазина Lidl и Kaufland. Необходимо проверить можем
    ли мы сходить в магазин
     */
        boolean isLidlOpen = false;
        boolean isKauflandOpen= true;

        boolean canGoShoping = isLidlOpen || isKauflandOpen;
        System.out.println(canGoShoping );



    }
}
