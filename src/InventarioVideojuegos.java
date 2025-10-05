import java.util.ArrayList;
import java.util.List;

/**
 //Patrón Singleton: Administra el inventario de videojuegos.
 //Se asegura de que solo exista una única instancia de este inventario.
 */
public class InventarioVideojuegos {
    private static InventarioVideojuegos instancia;
    private List<Videojuego> videojuegos;


    private InventarioVideojuegos() {
        videojuegos = new ArrayList<>();
        // Agregamos algunos juegos de ejemplo
        videojuegos.add(new Videojuego("The Witcher 3", "RPG", "PC"));
        videojuegos.add(new Videojuego("Red Dead Redemption 2", "Acción-Aventura", "PlayStation"));
        videojuegos.add(new Videojuego("Super Mario Odyssey", "Plataformas", "Nintendo Switch"));
        videojuegos.add(new Videojuego("Cyberpunk 2077", "RPG", "PC"));
        videojuegos.add(new Videojuego("God of War", "Acción", "PlayStation"));
    }

    // Método estático para obtener la única instancia.
    public static InventarioVideojuegos getInstancia() {
        if (instancia == null) {
            instancia = new InventarioVideojuegos();
        }
        return instancia;
    }

    public List<Videojuego> getVideojuegos() {
        return videojuegos;
    }
}