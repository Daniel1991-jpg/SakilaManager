package data;

import java.util.ArrayList;
import java.util.List;

public abstract class DataContext<T> implements iDatapost<T> {
    protected List<T> lista = new ArrayList<>();
    protected int ultimoId = 0;
    protected List<T> inactivos = new ArrayList<>();

    @Override
    public final T post(T entidad) {
        lista.add(entidad);
        ultimoId++;
        System.out.println(" Registro agregado correctamente");
        return entidad;
    }

    @Override
    public T get(int id) {
        if (id >= 0 && id < lista.size()) {
            return lista.get(id);
        }
        System.out.println(" Registro con ID " + id + " no encontrado");
        return null;
    }

    @Override
    public List<T> get(String criterio) {
        List<T> resultados = new ArrayList<>();
        for (T item : lista) {
            if (item.toString().toLowerCase().contains(criterio.toLowerCase())) {
                resultados.add(item);
            }
        }
        System.out.println(" Se encontraron " + resultados.size() + " coincidencias");
        return resultados;
    }

    @Override
    public List<T> get() {
        return new ArrayList<>(lista);
    }

    @Override
    public final boolean put(T entidad) {
        int indice = lista.indexOf(entidad);
        if (indice != -1) {
            lista.set(indice, entidad);
            System.out.println(" Registro actualizado correctamente");
            return true;
        }
        System.out.println(" No se pudo actualizar: registro no encontrado");
        return false;
    }

    @Override
    public final boolean delete(int id) {
        if (id >= 0 && id < lista.size()) {
            T eliminado = lista.remove(id);
            inactivos.add(eliminado);
            System.out.println(" Registro marcado como inactivo");
            return true;
        }
        System.out.println(" No se pudo eliminar: índice inválido");
        return false;
    }

    public int contar() {
        return lista.size();
    }

    public List<T> getInactivos() {
        return new ArrayList<>(inactivos);
    }
}
