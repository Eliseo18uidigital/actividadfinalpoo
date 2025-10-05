import java.util.List;
import java.util.stream.Collectors;

/**
 * Interfaz para el Patrón Strategy.
 // Define el método que deben implementar todas las estrategias de búsqueda.
 */
public interface EstrategiaBusqueda {
    List<Videojuego> buscar(List<Videojuego> juegos, String criterio);
}

/**
 // Estrategia concreta para buscar por género.
 */
class BusquedaPorGenero implements EstrategiaBusqueda {
    @Override
    public List<Videojuego> buscar(List<Videojuego> juegos, String genero) {
        // Uso de Streams y lambdas para filtrar la colección[cite: 18, 20].
        return juegos.stream()
                .filter(juego -> juego.getGenero().equalsIgnoreCase(genero))
                .collect(Collectors.toList());
    }
}

/**
 // Estrategia concreta para buscar por plataforma.
 */
class BusquedaPorPlataforma implements EstrategiaBusqueda {
    @Override
    public List<Videojuego> buscar(List<Videojuego> juegos, String plataforma) {
        // Uso de Streams y lambdas para filtrar la colección[cite: 18, 20].
        return juegos.stream()
                .filter(juego -> juego.getPlataforma().equalsIgnoreCase(plataforma))
                .collect(Collectors.toList());
    }
}