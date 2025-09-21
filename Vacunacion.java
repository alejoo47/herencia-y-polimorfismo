public class Vacunacion extends ServicioAtencion {
    private String tipoVacuna;
    private String numeroDosis;

    public Vacunacion(String fecha, Paciente paciente, Medico medico, CentroSalud centro, 
                        String tipoVacuna, String numeroDosis) {
        super(fecha, paciente, medico, centro);
        this.tipoVacuna = tipoVacuna;
        this.numeroDosis = numeroDosis;
    }

    @Override
    public double calcularCosto() {
        return 0.0;
    }

    @Override
    public String descripcion() {
        return "Vacunación: " + this.tipoVacuna + ", Dosis: " + this.numeroDosis;
    }
}