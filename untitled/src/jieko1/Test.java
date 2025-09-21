package jieko1;

public class Test {
    public static void main(String[] args) {
        PingPangSportsman pps = new PingPangSportsman("张继科", 28);
        System.out.println(pps.getName() + "," + pps.getAge());
        pps.teachEnglish();
        pps.study();
    }
}
