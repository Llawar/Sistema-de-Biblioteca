package biblioteca.modelos;

public class Libro {
    private int id;
    private String titulo;

    public Libro(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    // Este método es la CLAVE para que el JComboBox muestre el título del libro
    @Override
    public String toString() {
        return this.titulo;
    }
}