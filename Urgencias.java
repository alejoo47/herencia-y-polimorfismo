public class Urgencias extends ServicioAtencion {
    private String tipoEmergencia;

    public Urgencias(String fecha, Paciente paciente, Medico medico, CentroSalud centro, 
                        String tipoEmergencia) {
        super(fecha, paciente, medico, centro);
        this.tipoEmergencia = tipoEmergencia;
    }

    @Override
    public double calcularCosto() {
        double costoBase = 150.0;
        double costoAdicional = 0.0;

        if (this.tipoEmergencia.equals("grave")) {
            costoAdicional = 100.0;
        }
        
        return costoBase + costoAdicional;
    }

    @Override
    public String descripcion() {
        return "Atención de Urgencias: " + this.tipoEmergencia;
    }
}