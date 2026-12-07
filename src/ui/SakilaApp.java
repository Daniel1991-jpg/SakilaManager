package ui;

import controllers.*;
import models.*;
import reports.GeneradorReportes;
import java.util.List;
import java.util.Scanner;


public class SakilaApp {
    private static Scanner scanner = new Scanner(System.in);
    private static PaisController paises = new PaisController();
    private static CiudadController ciudades = new CiudadController();
    private static DireccionController direcciones = new DireccionController();
    private static ClienteController clientes = new ClienteController();

    public static void main(String[] args) {
        System.out.println("--- Juan Daniel Popa Adame ---");
        System.out.println(" SAKILA — SISTEMA DE GESTIÓN");

        int opcion;
        do {
            System.out.println("\n== MENÚ PRINCIPAL ==");
            System.out.println("1.  Gestión de Países");
            System.out.println("2.  Gestión de Ciudades");
            System.out.println("3.  Gestión de Direcciones");
            System.out.println("4.  Gestión de Clientes");
            System.out.println("5.  Ver resúmenes y reportes");
            System.out.println("0.  Salir del sistema");
            System.out.print("Seleccione una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Por favor ingrese un número: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    menuPaises();
                    break;
                case 2:
                    menuCiudades();
                    break;
                case 3:
                    menuDirecciones();
                    break;
                case 4:
                    menuClientes();
                    break;
                case 5:
                    generarReportes();
                    break;
                case 0:
                    System.out.println("\n ¡Gracias por nuestro - SISTEMA DE GESTIÓN! Hasta pronto.");
                    break;
                default:
                    System.out.println(" Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void menuPaises() {
        int opcion;
        do {
            System.out.println("\n----- GESTIÓN DE PAÍSES -----");
            System.out.println("1. Agregar país");
            System.out.println("2. Ver todos los países");
            System.out.println("3. Buscar país");
            System.out.println("4. Eliminar país");
            System.out.println("5. Cantidad total");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione: ");

            while (!scanner.hasNextInt()) scanner.next();
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del país: ");
                    String nombrePais = scanner.nextLine();
                    Pais nuevoPais = new Pais(paises.contar() + 1, nombrePais);
                    paises.post(nuevoPais);
                    break;
                case 2:
                    List<Pais> listaPaises = paises.get();
                    if (listaPaises.isEmpty()) System.out.println(" No hay países registrados");
                    else listaPaises.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Buscar por nombre: ");
                    String buscar = scanner.nextLine();
                    paises.get(buscar).forEach(System.out::println);
                    break;
                case 4:
                    System.out.print("Índice a eliminar: ");
                    int idxPais = scanner.nextInt();
                    paises.delete(idxPais);
                    break;
                case 5:
                    System.out.println(" Total de países: " + paises.contar());
                    break;
            }
        } while (opcion != 0);
    }


    private static void menuCiudades() {
        int opcion;
        do {
            System.out.println("\n----- GESTIÓN DE CIUDADES -----");
            System.out.println("1. Agregar ciudad");
            System.out.println("2. Ver todas las ciudades");
            System.out.println("3. Buscar ciudad");
            System.out.println("4. Eliminar ciudad");
            System.out.println("5. Cantidad total");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione: ");

            while (!scanner.hasNextInt()) scanner.next();
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la ciudad: ");
                    String nombreCiudad = scanner.nextLine();
                    System.out.print("Índice del país al que pertenece: ");
                    int idxPais = scanner.nextInt();
                    Pais pais = paises.get(idxPais);
                    if (pais != null) {
                        Ciudad nuevaCiudad = new Ciudad(ciudades.contar() + 1, nombreCiudad, pais);
                        ciudades.post(nuevaCiudad);
                    } else System.out.println(" País no encontrado. Cree primero el país.");
                    scanner.nextLine();
                    break;
                case 2:
                    List<Ciudad> listaCiudades = ciudades.get();
                    if (listaCiudades.isEmpty()) System.out.println(" No hay ciudades registradas");
                    else listaCiudades.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Buscar por nombre: ");
                    String buscar = scanner.nextLine();
                    ciudades.get(buscar).forEach(System.out::println);
                    break;
                case 4:
                    System.out.print("Índice a eliminar: ");
                    int idxCiudad = scanner.nextInt();
                    ciudades.delete(idxCiudad);
                    break;
                case 5:
                    System.out.println(" Total de ciudades: " + ciudades.contar());
                    break;
            }
        } while (opcion != 0);
    }


    private static void menuDirecciones() {
        int opcion;
        do {
            System.out.println("\n----- GESTIÓN DE DIRECCIONES -----");
            System.out.println("1. Agregar dirección");
            System.out.println("2. Ver todas las direcciones");
            System.out.println("3. Buscar dirección");
            System.out.println("4. Eliminar dirección");
            System.out.println("5. Cantidad total");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione: ");

            while (!scanner.hasNextInt()) scanner.next();
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Dirección: ");
                    String direccion = scanner.nextLine();
                    System.out.print("Distrito: ");
                    String distrito = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = scanner.nextLine();
                    System.out.print("Índice de la ciudad: ");
                    int idxCiudad = scanner.nextInt();
                    Ciudad ciudad = ciudades.get(idxCiudad);
                    if (ciudad != null) {
                        Direccion nuevaDir = new Direccion(direcciones.contar() + 1, direccion, distrito, ciudad, telefono);
                        direcciones.post(nuevaDir);
                    } else System.out.println(" Ciudad no encontrada. Cree primero la ciudad.");
                    scanner.nextLine();
                    break;
                case 2:
                    List<Direccion> listaDirs = direcciones.get();
                    if (listaDirs.isEmpty()) System.out.println(" No hay direcciones registradas");
                    else listaDirs.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Buscar: ");
                    String buscar = scanner.nextLine();
                    direcciones.get(buscar).forEach(System.out::println);
                    break;
                case 4:
                    System.out.print("Índice a eliminar: ");
                    int idxDir = scanner.nextInt();
                    direcciones.delete(idxDir);
                    break;
                case 5:
                    System.out.println(" Total de direcciones: " + direcciones.contar());
                    break;
            }
        } while (opcion != 0);
    }


    private static void menuClientes() {
        int opcion;
        do {
            System.out.println("\n----- GESTIÓN DE CLIENTES -----");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Ver todos los clientes");
            System.out.println("3. Buscar cliente");
            System.out.println("4. Eliminar cliente");
            System.out.println("5. Cantidad total");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione: ");

            while (!scanner.hasNextInt()) scanner.next();
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Índice de dirección: ");
                    int idxDir = scanner.nextInt();
                    Direccion dir = direcciones.get(idxDir);
                    if (dir != null) {
                        Cliente nuevoCli = new Cliente(clientes.contar() + 1, nombre, apellido, email, dir);
                        clientes.post(nuevoCli);
                    } else System.out.println(" Dirección no encontrada. Cree primero la dirección.");
                    scanner.nextLine();
                    break;
                case 2:
                    List<Cliente> listaClis = clientes.get();
                    if (listaClis.isEmpty()) System.out.println(" No hay clientes registrados");
                    else listaClis.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Buscar por nombre/email: ");
                    String buscar = scanner.nextLine();
                    clientes.get(buscar).forEach(System.out::println);
                    break;
                case 4:
                    System.out.print("Índice a eliminar: ");
                    int idxCli = scanner.nextInt();
                    clientes.delete(idxCli);
                    break;
                case 5:
                    System.out.println(" Total de clientes: " + clientes.contar());
                    break;
            }
        } while (opcion != 0);
    }


    private static void generarReportes() {
        System.out.println("\n----- GENERACIÓN DE REPORTES -----");
        GeneradorReportes.mostrarResumen(paises, "Países");
        GeneradorReportes.mostrarResumen(ciudades, "Ciudades");
        GeneradorReportes.mostrarResumen(direcciones, "Direcciones");
        GeneradorReportes.mostrarResumen(clientes, "Clientes");

        System.out.println("\n¿Desea exportar los datos a archivos? (s/n): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        if (respuesta.equals("s")) {
            GeneradorReportes.exportarTexto("paises_reporte", paises.get());
            GeneradorReportes.exportarTexto("ciudades_reporte", ciudades.get());
            GeneradorReportes.exportarTexto("clientes_reporte", clientes.get());
            GeneradorReportes.exportarCSV("clientes_csv", clientes.get());
            System.out.println(" Todos los reportes fueron generados en la carpeta del proyecto.");
        }
    }
}
