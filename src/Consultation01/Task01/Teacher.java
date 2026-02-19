package Consultation01.Task01;

public class Teacher {
    String lesson;
    int numberHours;
    double rateForHour;

    public Teacher(String lesson,  int numberHours, double rateForHour) {
        this.lesson = lesson;
        this.numberHours = numberHours;
        this.rateForHour = rateForHour;
    }
    public void Teacher(int numberHours, double rateForHour) {

    }
}

//package Consultation1.Task_01;
//
//public class Teacher {
//    String lesson;
//    int numberHours;
//    int numberStudents;
//
//    public Teacher(String lesson, int numberHours, int numberStudents) {
//        this.lesson = lesson;
//        this.numberHours = numberHours;
//        this.numberStudents = numberStudents;
//    }
//
//    public void Teacher(int numberHour, int numberStudents) {
//        if (numberHours < 0 || numberStudents < 0) {
//            System.out.println("Значение не должно быть отрицательным");
//        } else {
//            this.numberHours = numberHours;
//            this.numberStudents = numberStudents;
//
//        }
//
//    }
//
//}