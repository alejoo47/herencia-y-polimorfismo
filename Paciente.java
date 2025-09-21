public class Paciente extends Persona {
    private String motivoConsulta;
    private String lugarAtencion;
    private String medicoAtendio;
    private String fechaAtencion;

    public Paciente(String codigo, String apellidos, String nombres, String sexo, String direccion, 
                    String motivoConsulta, String lugarAtencion, String medicoAtendio, String fechaAtencion) {
        super(codigo, apellidos, nombres, sexo, direccion);
        this.motivoConsulta = motivoConsulta;
        this.lugarAtencion = lugarAtencion;
        this.medicoAtendio = medicoAtendio;
        this.fechaAtencion = fechaAtencion;
    }

    @Override
    public String tipoIdentificacion() {
        return "Paciente";
    }
}