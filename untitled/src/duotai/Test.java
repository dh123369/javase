package duotai;

public class Test {
    public static void main(String[] args) {
        People p = new People("小明",18);
        Animal d = new Dog(2,"白色","旺财");
        Animal c = new Cat(3,"黑色","咪咪");

        p.KeepPet(d,"骨头");
        p.KeepPet(c,"鱼");
    }
}
