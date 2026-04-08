package service;

import model.Fine;

import java.util.List;

/**
 * Interfaz del servicio de multas
 */
public interface FinesService {
    
    /**
     * Read fines from a file
     * @param filePath Path to the file
     * @return List of fines
     */
    List<Fine> readFromFile(String filePath);

    /**
     * Import fines from a file and save them inside the repository
     * @param filePath Path to the file
     */
    void importFromFile(String filePath);

    /**
     * Find all the fines
     * @return List of fines
     */
    List<Fine> findAll();

    /**
     * Save a fine
     * @param item Fine to save
     * @return Saved fine
     */
    Fine save(Fine item);
    
    /**
     * Update a fine
     * @param id Fine identifier
     * @param item  Fine with updated data
     * @return Updated fine
     */
    //Fine update(int id, Fine item);
    
    /**
     * Delete a fine
     * @param item Fine to delete
     * @return If delete was ok or not
     */
    boolean delete(Fine item);
}
