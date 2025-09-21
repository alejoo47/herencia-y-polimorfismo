public class ConsultaExterna extends ServicioAtencion {
    
    public ConsultaExterna(String fecha, Paciente paciente, Medico medico, CentroSalud centro) {
        super(fecha, paciente, medico, centro);
    }

    @Override
    public double calcularCosto() {
        return 50.0; 
    }

    @Override
    public String descripcion() {
        return "Consulta Externa";
    }
}