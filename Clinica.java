public class Clinica extends CentroSalud {
    private String nivelComplejidad;
    private boolean tiene24hGuardia;

    public Clinica(String nombre, String direccion, 
                    String nivelComplejidad, boolean tiene24hGuardia) {
        super(nombre, direccion);
        this.nivelComplejidad = nivelComplejidad;
        this.tiene24hGuardia = tiene24hGuardia;
    }

    @Override
    public String descripcion() {
        return "Clínica: " + nombre + ", Nivel de Complejidad: " + nivelComplejidad;
    }
}