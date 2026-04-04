package packages;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class Airport {
    private List<Aircraft> fleet = new ArrayList<>();
    private LinkedList<String> log = new LinkedList<>();

    private Map<String, String> rentRegistry = new HashMap<>(); // Учет аренды
    private Map<String, String> maintenanceLog = new HashMap<>(); // Учет техосмотров

    private Scanner sc = new Scanner(System.in);
    private final int PWD = 61206;
    private final String FILE_NAME = "airport_data.csv";

    private void addLog(String action) {
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        log.addFirst(timeStamp + ": " + action);
    }

    public void add(int type) {
        try {
            System.out.print("Модель: "); String m = sc.nextLine();
            System.out.print("Дальность: "); double r = Double.parseDouble(sc.nextLine());
            System.out.print("Грузоподъемность: "); double c = Double.parseDouble(sc.nextLine());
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
            System.out.println("Успешно добавлено.");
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

    public void editAircraft() {
        show();
        if (fleet.isEmpty()) return;
        System.out.print("Введите индекс аппарата для редактирования: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            fleet.get(id).edit(sc);
            addLog("Отредактирован аппарат: " + fleet.get(id).getModel());
        } catch (Exception e) { System.out.println("Неверный индекс."); }
    }

    public void processRent() {
        show();
        if (fleet.isEmpty()) return;
        try {
            System.out.print("Индекс для аренды: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Имя клиента: ");
            String client = sc.nextLine();

            Aircraft a = fleet.get(id);
            a.rent(client);
            rentRegistry.put(a.getModel(), client);
            addLog("Аренда: " + a.getModel() + " -> " + client);
        } catch (Exception e) { System.out.println("Ошибка ввода."); }
    }

    public void processMaintenance() {
        show();
        if (fleet.isEmpty()) return;
        try {
            System.out.print("Индекс для техосмотра: ");
            int id = Integer.parseInt(sc.nextLine());

            Aircraft a = fleet.get(id);
            a.performMaintenance();

            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            maintenanceLog.put(a.getModel(), "Пройдено ТО: " + date);
            addLog("Техосмотр проведен: " + a.getModel());
        } catch (Exception e) { System.out.println("Ошибка ввода."); }
    }

    public void showStats() {
        if (fleet.isEmpty()) {
            System.out.println("Нет данных для статистики.");
            return;
        }

        Map<String, Long> countByType = fleet.stream()
                .collect(Collectors.groupingBy(a -> a.getClass().getSimpleName(), Collectors.counting()));
        System.out.println("Количество по типам: " + countByType);

        DoubleSummaryStatistics dss = fleet.stream()
                .collect(Collectors.summarizingDouble(Aircraft::getRange));
        System.out.println("Средняя дальность по парку: " + String.format("%.2f", dss.getAverage()));

        PriorityQueue<Aircraft> top = new PriorityQueue<>(Comparator.comparingDouble(Aircraft::getCapacity).reversed());
        top.addAll(fleet);
        System.out.println("\nТоп-3 самых грузоподъемных:");
        for(int i = 0; i < 3 && !top.isEmpty(); i++) {
            System.out.println((i+1) + ". " + top.poll());
        }
    }

    public void filter() {
        System.out.println("[1] По году\n[2] По типу\n[3] По минимальной дальности");
        try {
            int op = Integer.parseInt(sc.nextLine());
            if (op == 1) {
                System.out.print("Показать новее года: ");
                int y = Integer.parseInt(sc.nextLine());
                fleet.stream().filter(a -> a.getYear() > y).forEach(System.out::println);
            } else if (op == 2) {
                System.out.print("Тип (plane/helicopter/drone): ");
                String t = sc.nextLine().toLowerCase();
                fleet.stream().filter(a -> a.getClass().getSimpleName().toLowerCase().contains(t)).forEach(System.out::println);
            } else if (op == 3) {
                System.out.print("Минимальная дальность: ");
                double minR = Double.parseDouble(sc.nextLine());
                fleet.stream().filter(a -> a.getRange() >= minR).forEach(System.out::println);
            }
        } catch (Exception e) { System.out.println("Ошибка ввода."); }
    }

    public void sortFleet() {
        System.out.println("1: По году, 2: По цене, 3: По модели");
        try {
            int f = Integer.parseInt(sc.nextLine());
            Comparator<Aircraft> c;
            switch(f) {
                case 1: c = Comparator.comparingInt(Aircraft::getYear); break;
                case 2: c = Comparator.comparingDouble(Aircraft::getPrice); break;
                default: c = Comparator.comparing(Aircraft::getModel); break;
            }
            fleet.sort(c);
            System.out.println("Отсортировано.");
            show();
        } catch (Exception e) { System.out.println("Ошибка ввода."); }
    }

    public void save() {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(FILE_NAME), StandardCharsets.UTF_8))) {
            for (Aircraft a : fleet) {
                pw.println(a.table());
            }
            System.out.println("Данные успешно сохранены в файл (UTF-8).");
        } catch (Exception e) { System.out.println("Ошибка сохранения: " + e.getMessage()); }
    }

    public void load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return; // Если файла нет при старте, просто игнорируем

        fleet.clear();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(FILE_NAME), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(";");
                if (p.length == 6) {
                    String type = p[0];
                    String m = p[1];
                    double r = Double.parseDouble(p[2]);
                    double c = Double.parseDouble(p[3]);
                    int y = Integer.parseInt(p[4]);
                    double price = Double.parseDouble(p[5]);

                    if (type.equals("Plane")) fleet.add(new Plane(m, r, c, y, price));
                    else if (type.equals("Helicopter")) fleet.add(new Helicopter(m, r, c, y, price));
                    else if (type.equals("Drone")) fleet.add(new Drone(m, r, c, y, price));
                }
            }
            System.out.println("Данные загружены из файла.");
        } catch (Exception e) { System.out.println("Ошибка загрузки файла."); }
    }

    public void remove() {
        if (checkAdmin()) {
            show();
            if(fleet.isEmpty()) return;
            System.out.print("Индекс для удаления: ");
            try {
                Aircraft removed = fleet.remove(Integer.parseInt(sc.nextLine()));
                addLog("Удален объект: " + removed.getModel());
                System.out.println("Удалено.");
            } catch (Exception e) { System.out.println("Ошибка удаления."); }
        } else {
            System.out.println("Отказано в доступе.");
        }
    }

    public void showLog() {
        System.out.println("Журнал операций");
        log.forEach(System.out::println);
        System.out.println("Журнал ТО");
        maintenanceLog.forEach((k, v) -> System.out.println(k + " -> " + v));
    }

    private boolean checkAdmin() {
        System.out.print("Введите пароль администратора (61206): ");
        try { return Integer.parseInt(sc.nextLine()) == PWD; } catch (Exception e) { return false; }
    }
}