package Lesson09;

public abstract class LandAnimal extends Animal{
    /*
   Это поле логичнее объявить именно в классе LandAnimal,
   а не в классе Animal, так как объявив его в классе Animal
   это свойство унаследовали бы все, в том числе и рыбы
    */
    private  int legsCount;

    public LandAnimal(double weight, int legsCount) {
        super(weight);
        this.legsCount = legsCount;
    }

    public int getLegsCount() {
        return legsCount;
    }

    public void setLegsCount(int legsCount) {
        this.legsCount = legsCount;
    }


}
