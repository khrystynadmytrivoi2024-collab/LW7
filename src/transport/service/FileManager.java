package transport.service;

import transport.model.*;
import java.io.*;
import java.util.Locale;

public class FileManager {

    /**
     * Збереження поїзда у файл.
     */
    public static void saveTrainToFile(Train train, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Wagon w : train.getWagons()) {
                if (w instanceof PassengerWagon pwagon) {
                    String line = String.format(Locale.US,
                            "PassengerWagon;%s;%d;%.2f;%s",
                            pwagon.getWagonType().name(),
                            pwagon.getPassengers(),
                            pwagon.getBaggageWeight(),
                            pwagon.getComfortLevel().name());
                    pw.println(line);
                }
            }
            System.out.println("Файл успішно збережено: " + filename);
        } catch (IOException e) {
            System.out.println("Помилка при збереженні у файл: " + e.getMessage());
        }
    }

    /**
     * Завантаження поїзда з файлу.
     */
    public static Train loadTrainFromFile(String filename, String trainName) {
        Train train = new Train(trainName);
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Файл не знайдено: " + filename);
            return train;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("=== Вміст файлу ===");
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue; // пропускаємо порожні та коментарі
                System.out.println(line);
                String[] parts = line.split(";");
                if (parts.length != 5) continue;
                try {
                    WagonType type = WagonType.valueOf(parts[1].trim());
                    int passengers = Integer.parseInt(parts[2].trim());
                    double baggage = Double.parseDouble(parts[3].trim().replace(',', '.'));
                    ComfortLevel comfort = ComfortLevel.valueOf(parts[4].trim());
                    train.addWagon(new PassengerWagon(type, passengers, baggage, comfort));
                } catch (IllegalArgumentException ex) {
                    System.out.println("Пропущено рядок через помилку: " + line);
                }
            }
            System.out.println("Файл успішно завантажено: " + filename);
        } catch (IOException e) {
            System.out.println("Помилка при читанні файлу: " + e.getMessage());
        }
        return train;
    }
}