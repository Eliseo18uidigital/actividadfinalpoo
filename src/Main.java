import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal para ejecutar la aplicación.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Buscador buscador = new Buscador();

        System.out.println("Bienvenido al sistema de búsqueda de videojuegos :)");

        try {
            System.out.println("\nSelecciona un criterio de búsqueda por favor:");
            System.out.println("1. Por Género");
            System.out.println("2. Por Plataforma");
            System.out.print("Elige una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                buscador.setEstrategia(new BusquedaPorGenero());
                System.out.print("Introduce el género que desees buscar (ej: RPG, Acción): ");
                String genero = scanner.nextLine();
                List<Videojuego> resultados = buscador.ejecutarBusqueda(genero);

                System.out.println("\n--- Resultados de la Búsqueda ---");
                resultados.forEach(System.out::println);
                if (resultados.isEmpty()) {
                    System.out.println("No se encontraron juegos de ese género.");
                }

            } else if (opcion == 2) {
                buscador.setEstrategia(new BusquedaPorPlataforma());
                System.out.print("Introduce la plataforma (ej: PC, PlayStation): ");
                String plataforma = scanner.nextLine();
                List<Videojuego> resultados = buscador.ejecutarBusqueda(plataforma);

                System.out.println("\n--- Resultados de la Búsqueda ---");
                resultados.forEach(System.out::println);
                if (resultados.isEmpty()) {
                    System.out.println("No se encontraron juegos para esa plataforma.");
                }
            } else {
                // Mensaje de error personalizado[cite: 23].
                System.out.println("Error: Opción no válida. Debes elegir 1 o 2.");
            }

        } catch (InputMismatchException e) {
            // Gestionamos los errores para entradas no válidas.
            System.out.println("Error: Debes introducir un número válido para la opción.");
        } finally {
            // El bloque finally asegura que el programa no explote xd.
            System.out.println("\nLa búsqueda ha finalizado. Gracias por elegirnos :)");
            scanner.close();
        }
    }
}