package packages;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Airport airport = new Airport();
        Scanner scanner = new Scanner(System.in);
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
                        airport.filter();
                        break;
                    case "7":
                        airport.sortFleet();
                        break;
                    case "8":
                        handleFiles(scanner, airport);
                        break;
                    case "9":
                        airport.processRent();
                        break;
                    case "10":
                        airport.showStats();
                        break;
                    case "11":
                        airport.showLog();
                        break;
                    case "0":
                        System.out.println("Завершаем работу");
                        running = false;
                        break;
                    default:
                        System.out.println("Ошибка: Неверный пункт меню.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: Ожидалось числовое значение.");
            } catch (Exception e) {
                System.out.println("Произошла ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("[1-3] Добавить (1-Самолет, 2-Вертолет, 3-Дрон)");
        System.out.println("[4]   Показать весь авиапарк");
        System.out.println("[5]   Удалить объект");
        System.out.println("[6]   Фильтрация (Stream API)");
        System.out.println("[7]   Сортировка парка");
        System.out.println("[8]   Работа с файлами");
        System.out.println("[9]   Оформить аренду");
        System.out.println("[10]  Статистика");
        System.out.println("[11]  Журнал операций");
        System.out.println("[0]   Выход");
    }

    private static void handleFiles(Scanner scanner, Airport airport) {
        System.out.print("Выберите действие \n[1] Сохранить\n[2] Загрузить");
        String fileOp = scanner.nextLine();
        if (fileOp.equals("1")) {
            airport.save();
        } else if (fileOp.equals("2")) {
            airport.load();
        } else {
            System.out.println("Операция отменена.");
        }
    }
}