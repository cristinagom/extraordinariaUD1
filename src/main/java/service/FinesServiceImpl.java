package service;

import exception.FinesException;
import model.Fine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import repository.FinesRepository;
import storage.FinesStorage;

import java.io.File;
import java.util.List;

/**
 * Implementación del servicio de multas
 * Esta clase implementa la interfaz ProductoService para gestionar multas.
 */
public class FinesServiceImpl implements FinesService {
    private final Logger logger = LoggerFactory.getLogger(FinesServiceImpl.class.getName());

    private final FinesStorage storage;
    private final FinesRepository repository;

    /**
     * Constructor del servicio de multas
     * @param storage Almacenamiento de multas, para leer y escribir en ficheros
     * @param repository Repositorio de multas, para almacenar y gestionar multas en memoria
     */
    public FinesServiceImpl(FinesStorage storage, FinesRepository repository) {
        this.storage = storage;
        this.repository = repository;
    }

    /**
     * Lee las multas de un fichero
     * @param filePath Ruta del fichero
     * @return Lista de multas
     */
    @Override
    public List<Fine> readFromFile(String filePath) {
        logger.info("Leyendo multas de fichero: " + filePath);
        return storage.readFromFile(new File(filePath));
    }


    /**
     * Importa las multas de un fichero y las almacena en el repositorio
     * @param filePath Ruta del fichero
     */
    @Override
    public void importFromFile(String filePath) {
        logger.info("Importando productos de fichero: " + filePath);
        List<Fine> fines = readFromFile(filePath);
        fines.forEach(repository::save);
    }

    /**
     * Obtiene todas las multas del repositorio
     * @return Lista de multas
     */
    @Override
    public List<Fine> findAll() {
        logger.info("Obteniendo todas las multas");
        return repository.findAll();
    }


    /**
     * Guarda una multa
     * @param item to save
     * @return Saved fine
     * @throws RuntimeException si la multa no es válida
     */
    @Override
    public Fine save(Fine item) {
        logger.info("Saving fine: " + item);
        return repository.save(item); // Saving the fine
    }

    /**
     * Actualiza una multa por su id
     * @param id Identificador del producto
     * @param item Fine to update
     * @return Updated fine
     * @throws RuntimeException if the fine is not found or is invalid
     */

    /*@Override
    public Fine update(int id, Fine item) {
        //logger.info("Actualizando multa con id: " + id);
        try {
            //Fine updatedFine = repository.update(id, item); // Update the fine
            if (updatedFine == null) {
                throw new RuntimeException(new FinesException.FineNotFoundException(
                    "Fine not found with id: " + id));
            }
            return updatedFine;
        } catch (FinesException.FineInvalidaException e) {
            throw new RuntimeException(e);
        }
    }*/

    /**
     * Delete a fine
     * @param item Fine to be deleted
     * @return Deleted fine
     * @throws RuntimeException if the fine is not found
     */
    @Override
    public boolean delete(Fine item) {
        logger.info("Deleting fine...");
        if (!repository.delete(item)) {
            throw new RuntimeException(new FinesException.FineNotFoundException(
                "Fine not found: " + item));
        }
        return true;
    }
}
