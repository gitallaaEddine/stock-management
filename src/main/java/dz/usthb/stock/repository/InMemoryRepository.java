package dz.usthb.stock.repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import dz.usthb.stock.exception.DuplicateIdException;
import dz.usthb.stock.model.Identifiable;

public class InMemoryRepository<T extends Identifiable> implements Repository<T> {
    private final Map<Integer, T> items = new LinkedHashMap<>();

    @Override public void add(T item) {
        if (items.putIfAbsent(item.getId(), item) != null) {
            throw new DuplicateIdException("ID already used: " + item.getId());
        }
    }

    @Override public Optional<T> findById(int id) { return Optional.ofNullable(items.get(id)); }
    @Override public List<T> findAll() { return List.copyOf(items.values()); }
    @Override public boolean remove(int id) { return items.remove(id) != null; }
}
