import java.util.ArrayList;
import java.util.List;

public class SecretariaSalud {
    private List<Paciente> pacientes = new ArrayList<>();
    private List<Medico> medicos = new ArrayList<>();
    private List<CentroSalud> centros = new ArrayList<>();
    private List<ServicioAtencion> atenciones = new ArrayList<>();

    public void registrarPaciente(Paciente p) {
        pacientes.add(p);
    }

    public void registrarMedico(Medico m) {
        medicos.add(m);
    }

    public void registrarAtencion(ServicioAtencion atencion) {
        atenciones.add(atencion);
    }

    public void buscarAtencionesPorPaciente(String nombrePaciente) {
        for (ServicioAtencion atencion : atenciones) {
            if (atencion.paciente.getNombreCompleto().equals(nombrePaciente)) {
                System.out.println("Atención encontrada: " + atencion.descripcion() + 
                                   " en " + atencion.centro.nombre + 
                                   " costo: $" + atencion.calcularCosto());
            }
        }
    }

    public void calcularCostosTotales() {
        double costoTotal = 0;
        for (ServicioAtencion atencion : atenciones) {
            costoTotal += atencion.calcularCosto();
        }
        System.out.println("Costo total de todas las atenciones: $" + costoTotal);
    }
}