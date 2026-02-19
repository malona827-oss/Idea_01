package Lesson07.Task04;

public class Student extends Human{
    String schoolName;
    int course;

    public void study(){
        System.out.println("Студент учится");
    }
    /*
    @Override - аннотация. В данном случае аннотация говорит нам о том,
    что этот метод (run) - переопределённый метод супер-класса
     */
    @Override
    public void run(){
        System.out.println("Студент бежит");
    }
}
