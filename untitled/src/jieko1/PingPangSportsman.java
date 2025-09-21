package jieko1;

public class PingPangSportsman extends Sportsman implements English{

    public PingPangSportsman() {
    }

    public PingPangSportsman(String name, int age) {
        super(name, age);
    }

    @Override
    public void teachEnglish() {
        System.out.println("乒乓球运动员"+super.getName()+"在学习英语");
    }

    @Override
    public void study() {
        System.out.println("乒乓球运动员在学习如何打乒乓球");
    }
}
