package ex1.com.example.tp;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class CsvParser {
    private static final int MIN_SCORE = 50;
    public static List<Record> readCsv(String path) throws IOException {

//        File myObj = new File(path);
        List<Record> records = new ArrayList<>();

        try(var lines = Files.lines(Paths.get(path))){
            records = (List<Record>) lines.skip(1).map(line -> line.split(",")).filter(parts -> parts.length == 3).map(parts -> {
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double score = Double.parseDouble(parts[2].trim());
                    return new Record(id, name, score);
                } catch (NumberFormatException e) {
                    System.err.println("Ligne invalide ignorée : " + String.join(",", parts));
                    return null;
                }
            }).filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }
        return records;

//        if(myObj.exists()){
//            try (Scanner myReader = new Scanner(myObj)) {
//                while (myReader.hasNextLine()) {
//                    String data = myReader.nextLine();
//                    System.out.println(data);
//                }
//            } catch (FileNotFoundException e) {
//                System.out.println("An error occurred.");
//                e.printStackTrace();
//            }
//        }
//        else {
//            System.out.println("The file does not exist.");
//        }
    }

    public static void writeCsv(List<Record> records, String path) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(path))) {
            // En-tête
            writer.write("id,name,score");
            writer.newLine();

            // Données
            for (Record r : records) {
                writer.write(r.id() + "," + r.name() + "," + r.score());
                writer.newLine();
            }
        }
    }

    public static void main(String[] args) throws IOException {
        try {
            List<Record> allRecords = readCsv("data.csv");

            List<Record> passedRecords = allRecords.stream()
                    .filter(r -> r.score() >= 50)
                    .collect(Collectors.toList());

            System.out.println("Total d'enregistrements lus : " + allRecords.size());
            System.out.println("Enregistrements ayant réussi (>=50) : " + passedRecords.size());

            writeCsv(passedRecords, "passed.csv");

            System.out.println("Fichier passed.csv généré avec succès.");

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture/écriture du fichier : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
