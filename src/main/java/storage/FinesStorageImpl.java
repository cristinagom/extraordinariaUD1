package storage;

import exception.FinesException;
import model.Fine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class FinesStorageImpl implements FinesStorage {
    private final Logger logger = LoggerFactory.getLogger(FinesStorageImpl.class.getName());

    private Fine toFine(String[] linea) {
        int year = Integer.parseInt(linea[0]);
        int month = Integer.parseInt(linea[1]);
        int amount= Integer.parseInt(linea[2]);
        return new Fine(year, month, amount);
    }
    public List<Fine> readFromFile(File file) {
        logger.debug("Leyendo multas de fichero CSV: " + file);

        if (!file.exists() || !file.isFile() || !file.canRead()) {
            logger.error("El fichero no existe, o no es un fichero o no se puede leer: " + file);
            throw new RuntimeException(new FinesException.FinesStorageException(
                    "El fichero no existe, o no es un fichero o no se puede leer: " + file));
        }

        try {
            return Files.lines(file.toPath())
                    .skip(1) // Saltamos la cabecera
                    .map(line -> line.split(","))
                    .map(this::toFine)
                    .toList();
        } catch (IOException e) {
            logger.error("Error leyendo el fichero: " + file);
            //throw new RuntimeException(new FinesException.FinesStorageException("Error leyendo el fichero: " + file), e);
        }
        return List.of();
    }

}
