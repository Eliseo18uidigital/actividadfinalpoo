import java.util.List;

/**
 // Clase de contexto que utiliza una Estrategia de Búsqueda.
 // Requisito 1: Tercera clase principal del sistema.
 */
public class Buscador {
    private EstrategiaBusqueda estrategia;

    // Permite cambiar la estrategia en tiempo de ejecución.
    public void setEstrategia(EstrategiaBusqueda estrategia) {
        this.estrategia = estrategia;
    }

    public List<Videojuego> ejecutarBusqueda(String criterio) {
        List<Videojuego> todosLosJuegos = InventarioVideojuegos.getInstancia().getVideojuegos();
        return estrategia.buscar(todosLosJuegos, criterio);
    }
}