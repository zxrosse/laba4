package packages;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class C1 {
    static class C1Element implements Comparable<C1Element> {
        String name;
        int cipher;

        public C1Element(String name, int cipher) {
            this.name = name;
            this.cipher = cipher;
        }

        @Override
        public int compareTo(C1Element o) {
            return Integer.compare(this.cipher, o.cipher); // Упорядочивание по возрастанию шифров
        }

        @Override
        public String toString() {
            return "Объект: " + name + " | Шифр: " + cipher;
        }
    }

    public static void runTask() {
        String fileName = "objects.txt";
        createDummyFileIfNotExists(fileName);

        List<C1Element> listC1 = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                if (parts.length >= 2) {
                    listC1.add(new C1Element(parts[0], Integer.parseInt(parts[1])));
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        System.out.println("Исходный список:");
        listC1.forEach(System.out::println);

        Collections.sort(listC1);

        List<C1Element> compressedList = new ArrayList<>();
        Set<String> seenNames = new HashSet<>();

        for (C1Element el : listC1) {
            if (!seenNames.contains(el.name)) {
                compressedList.add(el);
                seenNames.add(el.name);
            }
        }

        System.out.println("\nСжатый и отсортированный список C1:");
        compressedList.forEach(System.out::println);
    }

    private static void createDummyFileIfNotExists(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
                pw.println("двигатель 500");
                pw.println("турбина 102");
                pw.println("двигатель 105");
                pw.println("крыло 200");
            } catch (Exception e) {
                System.out.println("Не удалось создать тестовый файл.");
            }
        }
    }
}