package packages;
public class Drone extends Aircraft {
    public Drone(String m, double r, double c, int y, double p) { super(m, r, c, y, p); }
    @Override
    public void startEngine() { System.out.println("Дрон " + model + ": моторы активны."); }
}