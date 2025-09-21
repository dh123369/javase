package duotai;

public class Cat extends Animal{
    private String name;

    public Cat() {

    }

    public Cat(int age, String color, String name) {
        super(age, color);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void eat(String something) {
        System.out.println(getAge() + "岁的" + getColor() + "颜色的" + name + "正在吃" + something);

    }
}
