public class Hospital extends CentroSalud {
    private String nivelComplejidad; 
    private int numeroCamas;
    private boolean tieneUCI; 

    public Hospital(String nombre, String direccion, 
                    String nivelComplejidad, int numeroCamas, boolean tieneUCI) {
        super(nombre, direccion);
        this.nivelComplejidad = nivelComplejidad;
        this.numeroCamas = numeroCamas;
        this.tieneUCI = tieneUCI;
    }

    @Override
    public String descripcion() {
        return "Hospital: " + nombre + ", Nivel de Complejidad: " + nivelComplejidad + ", Camas: " + numeroCamas;
    }
}