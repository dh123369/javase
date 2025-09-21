package duixaing;

public class GirlFriend {
    private int age;

    public void setAge(int a) {
        if(a > 18) {
            age = a;
        }else {
            System.out.println("年龄不合法");
        }
    }

    public int getAge() {
        return age;
    }

//    ait + insert
//    ait + fn + insert   这些都是快速生成构造方法
    public GirlFriend(int age) {
        this.age = age;
    }
}
