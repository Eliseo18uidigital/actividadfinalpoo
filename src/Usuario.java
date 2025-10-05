import java.util.ArrayList;
import java.util.List;

/**
 // Clase principal que representa a un Usuario del sistema.
 // Implementa una relación de agregación con Videojuego.
 */
public class Usuario {
    protected String nombreUsuario;
    private List<Videojuego> favoritos;

    public Usuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
        this.favoritos = new ArrayList<>();
    }

    public void agregarFavorito(Videojuego juego) {
        favoritos.add(juego);
        System.out.println("'" + juego.getTitulo() + "' agregado a favoritos de " + this.nombreUsuario);
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }
}

/**
 // Subclase que hereda de Usuario.
 */
class UsuarioPremium extends Usuario {
    public UsuarioPremium(String nombreUsuario) {
        super(nombreUsuario);
    }

    public void accederContenidoExclusivo() {
        System.out.println("El usuario premium '" + this.nombreUsuario + "' tiene acceso a contenido exclusivo.");
    }
}