package packages;
public class Plane extends Aircraft {
    public Plane(String m, double r, double c, int y, double p) { super(m, r, c, y, p); }
    @Override
    public void startEngine() { System.out.println("Самолет " + model + ": двигатели запущены."); }
}