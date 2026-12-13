package unit04.college.util;

import java.util.ArrayList;
import java.util.List;
import unit04.college.model.Identifiable;

/**
 * A GENERIC class: stores any type T that is Identifiable. (Lab 4, used by P13.)
 *
 * @param <T> the type of item kept in the repository
 * @author sandeeprsuthar
 */
public class Repository<T extends Identifiable> {
    private final List<T> items = new ArrayList<>();

    public boolean add(T item) {
        if (findById(item.getId()) != null) return false;      // ids must be unique
        return items.add(item);
    }

    public T findById(String id) {
        for (T t : items) if (t.getId().equals(id)) return t;
        return null;
    }

    public List<T> all() { return new ArrayList<>(items); }

    public int size() { return items.size(); }
}
