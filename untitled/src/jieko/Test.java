package jieko;

public class Test {
    public static void main(String[] args) {
        Dog dog = new Dog("大黄",9);
        System.out.println(dog.getName() + "," + dog.getAge());
        dog.eat();
        dog.swim();

        Rabbit r = new Rabbit("小白",5);
        System.out.println(r.getName() + "," + r.getAge());
        r.eat();
    }
}
