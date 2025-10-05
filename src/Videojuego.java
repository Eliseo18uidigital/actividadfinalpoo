/**
 //Clase principal que representa un Videojuego.
 // Requisito 1: Definir al menos 3 clases principales.
 */
public class Videojuego {
    private String titulo;
    private String genero;
    private String plataforma;

    public Videojuego(String titulo, String genero, String plataforma) {
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
    }

    // Getters para acceder a los atributos
    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public String getPlataforma() { return plataforma; }

    @Override
    public String toString() {
        return "Juego: " + titulo + " | Género: " + genero + " | Plataforma: " + plataforma;
    }
}