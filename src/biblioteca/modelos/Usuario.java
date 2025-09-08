package biblioteca.modelos;

public class Usuario {
    private int id;
    private String nombre;

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    // Este método es la CLAVE para que el JComboBox muestre el nombre del usuario
    @Override
    public String toString() {
        return this.nombre;
    }
}
