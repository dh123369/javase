package duixaing;

public class cooker extends people{
    public cooker() {
    }

    public cooker(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void work() {
        System.out.println("厨师正在做饭");
    }
}
