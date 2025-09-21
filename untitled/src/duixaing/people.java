package duixaing;

public class people {
    // 标准的JavaBean
    //1.类名见名知意
    //2.所有的成员变量都需要私有
    //3.构造方法（空参  带全部参数的构造）
    //4.所有的成员变量都需要提供get/set方法

    private int id;
    private String name;
    private double salary;

    public people() {
    }

    public people(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    //工作
    public void work(){
        System.out.println("我在工作");
    }

    //吃饭
    public void eat() {
        System.out.println("我在吃饭");
    }
}
