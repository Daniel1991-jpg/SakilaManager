package reports;

import data.DataContext;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;


public class GeneradorReportes {

    public static <T> void exportarTexto(String nombreArchivo, List<T> datos) {
        try (FileWriter escritor = new FileWriter(nombreArchivo + ".txt")) {
            escritor.write("== REPORTE GENERADO ==\n");
            escritor.write("Total de registros: " + datos.size() + "\n\n");
            for (T item : datos) {
                escritor.write(item.toString() + "\n");
            }
            System.out.println(" Reporte de texto guardado: " + nombreArchivo + ".txt");
        } catch (IOException e) {
            System.err.println(" Error al generar reporte: " + e.getMessage());
        }
    }

    public static <T> void exportarCSV(String nombreArchivo, List<T> datos) {
        try (FileWriter escritor = new FileWriter(nombreArchivo + ".csv")) {
            escritor.write("Registro\n");
            for (T item : datos) {
                escritor.write(item.toString() + "\n");
            }
            System.out.println("Reporte CSV guardado: " + nombreArchivo + ".csv");
        } catch (IOException e) {
            System.err.println("Error al generar CSV: " + e.getMessage());
        }
    }


    public static <T> void mostrarResumen(DataContext<T> contexto, String nombreEntidad) {
        System.out.println("\n== RESUMEN: " + nombreEntidad.toUpperCase() + " ==");
        System.out.println("Registros activos:   " + contexto.contar());
        System.out.println("Registros inactivos: " + contexto.getInactivos().size());
        System.out.println("Total general:       " + (contexto.contar() + contexto.getInactivos().size()));
    }
}
