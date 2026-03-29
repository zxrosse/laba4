package packages;
import java.io.Serializable;
import java.util.Scanner;

public abstract class Aircraft implements Serializable, Flyable, Maintainable, Rentable {
    protected String model;
    protected double range, capacity, price;
    protected int year;

    public Aircraft(String model, double range, double capacity, int year, double price) {
        this.model = model;
        this.range = range;
        this.capacity = capacity;
        this.year = year;
        this.price = price;
    }

    public String getModel() { return model; }
    public double getRange() { return range; }
    public double getCapacity() { return capacity; }
    public int getYear() { return year; }
    public double getPrice() { return price; }

    @Override
    public void performMaintenance() {
        System.out.println("Технический осмотр " + model + " завершен.");
    }

    @Override
    public void rent(String customer) {
        System.out.println(model + " успешно арендован : " + customer);
    }

    public void edit(Scanner sc) {
        System.out.print("Новая дальность: "); this.range = Double.parseDouble(sc.nextLine());
        System.out.print("Новая грузоподъемность: "); this.capacity = Double.parseDouble(sc.nextLine());
        System.out.print("Новая цена: "); this.price = Double.parseDouble(sc.nextLine());
    }

    @Override
    public String toString() {
        return String.format("[%s] %s, Дальность: %.1f, Грузопод: %.1f, Год: %d, Цена: %.2f",
                getClass().getSimpleName(), model, range, capacity, year, price);
    }
}