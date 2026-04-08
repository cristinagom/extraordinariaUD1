package repository;

import model.Fine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class FinesRepositoryImpl implements FinesRepository {

    private final Logger logger = LoggerFactory.getLogger(FinesRepositoryImpl.class.getName());
    private final List<Fine> fines = new ArrayList<>();

    /**
     * Find all the fines
     * @return List of fines
     */
    @Override
    public List<Fine> findAll() {
        logger.debug("Finding all the fines");
        return fines.stream().toList();
    }

    /**
     * Save a fine
     * @param item Fine to save
     * @return Saved fine
     */
    @Override
    public Fine save(Fine item) {
        logger.debug("Saving fine: " + item);
        fines.add(item);
        return item;
    }

    /**
     * Update a fine
     * @param item Fine to update
     * @return Updated fine or null if not found
     */
    /*@Override
    public Fine update(Integer id, Fine item) {
        logger.debug("Updating fine with id: " + id);
        return fines.remove()put(id, item);
    }*/

    /**
     * Delete a fine
     * @param item Fine to delete
     * @return Deleted fine or null if not found
     */
    @Override
    public boolean delete(Fine item) {
        logger.debug("Deleting fine: " + item);
        return fines.remove(item);
    }
}
