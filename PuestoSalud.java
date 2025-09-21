public class PuestoSalud extends CentroSalud {
    private boolean ofreceVacunacion;
    private String horarioAtencion;

    public PuestoSalud(String nombre, String direccion, 
                        boolean ofreceVacunacion, String horarioAtencion) {
        super(nombre, direccion);
        this.ofreceVacunacion = ofreceVacunacion;
        this.horarioAtencion = horarioAtencion;
    }

    @Override
    public String descripcion() {
        return "Puesto de Salud: " + nombre + ", Horario: " + horarioAtencion + ", Ofrece vacunación: " + ofreceVacunacion;
    }
}