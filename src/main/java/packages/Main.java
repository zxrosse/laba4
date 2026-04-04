package packages;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Airport airport = new Airport();
        Scanner scanner = new Scanner(System.in);

        // Автоматическая загрузка данных при старте программы
        airport.load();

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Выберите действие: ");
            String input = scanner.nextLine();

            try {
                switch (input) {
                    case "1":
                    case "2":
                    case "3":
                        airport.add(Integer.parseInt(input));
                        break;
                    case "4":
                        airport.show();
                        break;
                    case "5":
                        airport.remove();
                        break;
                    case "6":
                        airport.editAircraft();
                        break;
                    case "7":
                        airport.filter();
                        break;
                    case "8":
                        airport.sortFleet();
                        break;
                    case "9":
                        airport.processRent();
                        break;
                    case "10":
                        airport.processMaintenance();
                        break;
                    case "11":
                        airport.showStats();
                        break;
                    case "12":
                        airport.showLog();
                        break;
                    case "13":
                        airport.save();
                        break;
                    case "14":
                        C1.runTask();
                        break;
                    case "0":
                        airport.save();
                        System.out.println("Данные сохранены. Завершаем работу.");
                        running = false;
                        break;
                    default:
                        System.out.println("Ошибка: Неверный пункт меню.");
                }
            } catch (Exception e) {
                System.out.println("Произошла ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("[1-3] Добавить (1-Самолет, 2-Вертолет, 3-Дрон)");
        System.out.println("[4]   Показать весь авиапарк");
        System.out.println("[5]   Удалить объект (только Админ)");
        System.out.println("[6]   Редактировать объект");
        System.out.println("[7]   Фильтрация (по типу, году, дальности)");
        System.out.println("[8]   Сортировка парка");
        System.out.println("[9]   Оформить аренду");
        System.out.println("[10]  Провести техосмотр");
        System.out.println("[11]  Статистика");
        System.out.println("[12]  Журнал операций и ТО");
        System.out.println("[13]  Принудительно сохранить данные (CSV)");
        System.out.println("[14]  Алгоритмическое задание 1 (Список C1)");
        System.out.println("[0]   Выход");
    }
}