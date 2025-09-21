public abstract class CentroSalud {
    protected String nombre;
    protected String direccion;

    public CentroSalud(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public abstract String descripcion();
}