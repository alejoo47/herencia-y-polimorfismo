public abstract class Persona {
    protected String codigo;
    protected String apellidos;
    protected String nombres;
    protected String sexo;
    protected String direccion;

    public Persona(String codigo, String apellidos, String nombres, String sexo, String direccion) {
        this.codigo = codigo;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.sexo = sexo;
        this.direccion = direccion;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    public abstract String tipoIdentificacion();
}