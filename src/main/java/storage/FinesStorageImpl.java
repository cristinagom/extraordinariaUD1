package storage;

import model.Fine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FinesStorageCsv {
    private Fine toFine(String[] linea) {
        int year = Integer.parseInt(linea[0]);
        int month = Integer.parseInt(linea[1]);
        int amount= Integer.parseInt(linea[2]);
        return new Fine(year, month, amount);
    }
    public void loadData() {
        try {
            //Opcion 1: obtener Array de Strings
            List<String> list = Files.readAllLines(Path.of("data/csv/fines.csv"));
            list.forEach(System.out::println);
            //Opcion 2: obtener Array de Alumnos
            List<Fine> alumnos = Files.lines(Path.of("data/csv/fines.csv"))
                    .skip(1)
                    .map(line -> line.split(","))
                    .map(this::toFine)
                    .toList();
            System.out.println(alumnos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
