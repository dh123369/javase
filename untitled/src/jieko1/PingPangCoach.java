package jieko1;

public class PingPangCoach extends Coach implements English{
    public PingPangCoach() {
    }

    public PingPangCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teach() {
        System.out.println("乒乓球教练教打球");
    }

    @Override
    public void teachEnglish() {
        System.out.println("乒乓球教练说英语");
    }
}
