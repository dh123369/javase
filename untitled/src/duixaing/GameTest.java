package duixaing;

public class GameTest {
    public static void main(String[] args){
        Role r1 = new Role("小邓",100,'男');
        Role r2 = new Role("小楠",100,'女');

        while (true){
//            r1攻击r2
            r1.attack(r2);
            if(r2.getBlood() == 0){
                System.out.println(r1.getName() + "k.o了" + r2.getName());
                break;
            }
//            r2攻击r1
            r2.attack(r1);
            if(r1.getBlood() == 0){
                System.out.println(r2.getName() + "k.o了" + r1.getName());
                break;
            }
        }

    }
}
