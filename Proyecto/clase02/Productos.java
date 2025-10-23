package clase02;

import java.util.ArrayList;
import java.util.Scanner;

public class Productos {

    // --- Clase Articulo ---
    static class Articulo {
        private int id;
        private String descripcion;
        private double precio;

        public Articulo(int id, String descripcion, double precio) {
            this.id = id;
            this.descripcion = descripcion;
            this.precio = precio;
        }

        public int getId() {
            return id;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }

        public double getPrecio() {
            return precio;
        }

        public void setPrecio(double precio) {
            this.precio = precio;
        }

        @Override
        public String toString() {
            return "ID: " + id + " | Descripción: " + descripcion + " | Precio: $" + precio;
        }
    }

    // --- Clase ArticuloService ---
    static class ArticuloService {
        private ArrayList<Articulo> articulos = new ArrayList<>();
        private int contadorId = 1;

        public void crearArticulo(String descripcion, double precio) {
            Articulo nuevo = new Articulo(contadorId++, descripcion, precio);
            articulos.add(nuevo);
            System.out.println(" Artículo creado con éxito.");
        }

        public void listarArticulos() {
            if (articulos.isEmpty()) {
                System.out.println(" No hay artículos cargados.");
            } else {
                System.out.println("\n Lista de artículos:");
                for (Articulo art : articulos) {
                    System.out.println(art);
                }
            }
        }

        public Articulo buscarPorId(int id) {
            for (Articulo art : articulos) {
                if (art.getId() == id) {
                    return art;
                }
            }
            return null;
        }

        public void modificarArticulo(int id, String nuevaDescripcion, double nuevoPrecio) {
            Articulo art = buscarPorId(id);
            if (art != null) {
                art.setDescripcion(nuevaDescripcion);
                art.setPrecio(nuevoPrecio);
                System.out.println(" Artículo modificado con éxito.");
            } else {
                System.out.println(" No se encontró el artículo con ID " + id);
            }
        }

        public void eliminarArticulo(int id) {
            Articulo art = buscarPorId(id);
            if (art != null) {
                articulos.remove(art);
                System.out.println(" Artículo eliminado correctamente.");
            } else {
                System.out.println(" No se encontró el artículo con ID " + id);
            }
        }
    }

    // --- Método main ---
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArticuloService service = new ArticuloService();
        int opcion;

        do {
            System.out.println("\n===== MENÚ DE ARTÍCULOS =====");
            System.out.println("1) Crear artículo");
            System.out.println("2) Listar artículos");
            System.out.println("3) Modificar artículo");
            System.out.println("4) Eliminar artículo");
            System.out.println("0) Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese descripción: ");
                    String desc = scanner.nextLine();
                    System.out.print("Ingrese precio: ");
                    double precio = scanner.nextDouble();
                    service.crearArticulo(desc, precio);
                    break;

                case 2:
                    service.listarArticulos();
                    break;

                case 3:
                    System.out.print("Ingrese ID del artículo a modificar: ");
                    int idMod = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nueva descripción: ");
                    String nuevaDesc = scanner.nextLine();
                    System.out.print("Nuevo precio: ");
                    double nuevoPrecio = scanner.nextDouble();
                    service.modificarArticulo(idMod, nuevaDesc, nuevoPrecio);
                    break;

                case 4:
                    System.out.print("Ingrese ID del artículo a eliminar: ");
                    int idDel = scanner.nextInt();
                    service.eliminarArticulo(idDel);
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println(" Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}