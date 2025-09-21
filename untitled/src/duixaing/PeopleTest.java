package duixaing;

public class PeopleTest {
    public static void main(String[] args) {
        Manager m = new Manager(1,"张三",10000,1000);
        cooker c = new cooker(2,"李四",8000);

        System.out.println(m.getId() + "\t" + m.getName() +
                "\t" + m.getSalary() + "\t" + m.getBouns());

        System.out.println(c.getId() + "\t" + c.getName() +
                "\t" + c.getSalary());

        m.work();
        m.eat();

        c.work();
        c.eat();
    }
}
