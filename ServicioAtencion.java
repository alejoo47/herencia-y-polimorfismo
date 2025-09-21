public abstract class ServicioAtencion {
    protected String fecha;
    protected Paciente paciente;
    protected Medico medico;
    protected CentroSalud centro;

    public ServicioAtencion(String fecha, Paciente paciente, Medico medico, CentroSalud centro) {
        this.fecha = fecha;
        this.paciente = paciente;
        this.medico = medico;
        this.centro = centro;
    }

    public abstract double calcularCosto();
    public abstract String descripcion();
}