package data;

import java.util.List;

public interface iDatapost<T> {
    T post(T entidad);
    T get(int id);
    List<T> get(String criterio);
    List<T> get();
    boolean put(T entidad);
    boolean delete(int id);
}
