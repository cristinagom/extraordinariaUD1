package storage;

import model.Fine;

import java.io.File;
import java.util.List;

/**
 * Interfaz para el almacenamiento de productos
 */
public interface FinesStorage {
    
    /**
     * Read fines from a file
     * @param file File to read from
     * @return List of fines
     */
    List<Fine> readFromFile(File file);

}
