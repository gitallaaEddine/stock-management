package dz.usthb.stock.repository;

import java.util.List;
import java.util.Optional;
import dz.usthb.stock.exception.NotFoundException;
import dz.usthb.stock.model.Identifiable;

/** Services depend on this abstraction, never on the storage itself (DIP). */
public interface Repository<T extends Identifiable> {
    void add(T item);
    Optional<T> findById(int id);
    List<T> findAll();
    boolean remove(int id);

    default T getById(int id) {
        return findById(id).orElseThrow(() -> new NotFoundException("No item with ID " + id));
    }
}
