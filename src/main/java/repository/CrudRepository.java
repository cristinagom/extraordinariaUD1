package repository;

import java.util.List;

public interface CrudRepository<T> {
    List<T> findAll();
    T save(T item);
    //T update(int id, T item);
    boolean delete(T item);
}
