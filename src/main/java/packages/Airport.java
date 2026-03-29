package packages;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Airport {
    private List<Aircraft> fleet = new ArrayList<>();
    private LinkedList<String> log = new LinkedList<>();
    private Map<String, String> rentRegistry = new HashMap<>();
    private Scanner sc = new Scanner(System.in);
    private final int PWD = 61206;

    private void addLog(String action) {
        log.addFirst(new Date() + ": " + action);
    }

    public void add(int type) {
        try {
            System.out.print("Модель: "); String m = sc.nextLine();
            System.out.print("Дальность: "); double r = Double.parseDouble(sc.nextLine());
            System.out.print("Грузопод: "); double c = Double.parseDouble(sc.nextLine());
            System.out.print("Год выпуска: "); int y = Integer.parseInt(sc.nextLine());
            System.out.print("Цена: "); double p = Double.parseDouble(sc.nextLine());

            Aircraft a;
            switch (type) {
                case 1: a = new Plane(m, r, c, y, p); break;
                case 2: a = new Helicopter(m, r, c, y, p); break;
                default: a = new Drone(m, r, c, y, p); break;
            }
            fleet.add(a);
            addLog("Добавлен аппарат " + m);
        } catch (Exception e) { System.out.println("Ошибка ввода данных."); }
    }

    public void show() {
        if (fleet.isEmpty()) System.out.println("Ангар пуст.");
        else {
            for (int i = 0; i < fleet.size(); i++) {
                System.out.println(i + ": " + fleet.get(i));
            }
        }
    }

    public void processRent() {
        show();
        System.out.print("Индекс для аренды: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Имя клиента: ");
        String client = sc.nextLine();
        Aircraft a = fleet.get(id);
        a.rent(client);
        rentRegistry.put(a.getModel(), client);
        addLog("Аренда: " + a.getModel() + " -> " + client);
    }

    public void showStats() {
        if (fleet.isEmpty()) return;
        DoubleSummaryStatistics dss = fleet.stream()
                .collect(Collectors.summarizingDouble(Aircraft::getRange));
        System.out.println("Средняя дальность: " + dss.getAverage());

        PriorityQueue<Aircraft> top = new PriorityQueue<>(Comparator.comparingDouble(Aircraft::getCapacity).reversed());
        top.addAll(fleet);
        System.out.println("Топ-3 грузоподъемных:");
        for(int i=0; i<3 && !top.isEmpty(); i++) System.out.println(top.poll());
    }

    public void filter() {
        System.out.println("[1] По году\n [2] По типу");
        int op = Integer.parseInt(sc.nextLine());
        if (op == 1) {
            System.out.print("Год: "); int y = Integer.parseInt(sc.nextLine());
            fleet.stream().filter(a -> a.getYear() > y).forEach(System.out::println);
        } else {
            System.out.print("Тип: "); String t = sc.nextLine().toLowerCase();
            fleet.stream().filter(a -> a.getClass().getSimpleName().toLowerCase().contains(t)).forEach(System.out::println);
        }
    }

    public void sortFleet() {
        System.out.println("1: Год, 2: Цена, 3: Модель");
        int f = Integer.parseInt(sc.nextLine());
        Comparator<Aircraft> c;
        switch(f) {
            case 1: c = Comparator.comparingInt(Aircraft::getYear); break;
            case 2: c = Comparator.comparingDouble(Aircraft::getPrice); break;
            default: c = Comparator.comparing(Aircraft::getModel); break;
        }
        fleet.sort(c);
        show();
    }

    public void save() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data.bin"))) {
            out.writeObject(fleet);
            System.out.println("Сохранено.");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.bin"))) {
            fleet = (List<Aircraft>) in.readObject();
            System.out.println("Загружено.");
        } catch (Exception e) { System.out.println("Файл не найден."); }
    }

    public void remove() {
        if (check()) {
            show();
            System.out.print("Индекс: ");
            fleet.remove(Integer.parseInt(sc.nextLine()));
            addLog("Удаление объекта");
        }
    }

    public void showLog() { log.forEach(System.out::println); }

    private boolean check() {
        System.out.print("Пароль: ");
        try { return Integer.parseInt(sc.nextLine()) == PWD; } catch (Exception e) { return false; }
    }
}