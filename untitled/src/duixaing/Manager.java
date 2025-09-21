package duixaing;

public class Manager extends people{
    private double bouns;

    public Manager() {
    }

    public Manager(int id, String name, double salary, double bouns) {
        super(id, name, salary);
        this.bouns = bouns;
    }

    public double getBouns() {
        return bouns;
    }

    public void setBouns(double bouns) {
        this.bouns = bouns;
    }

    @Override
    public void work() {
        System.out.println("经理正在管理");
    }
}
