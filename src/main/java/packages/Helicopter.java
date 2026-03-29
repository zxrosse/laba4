package packages;
public class Helicopter extends Aircraft {
    public Helicopter(String m, double r, double c, int y, double p) { super(m, r, c, y, p); }
    @Override
    public void startEngine() { System.out.println("Вертолет " + model + ": винты вращаются."); }
}