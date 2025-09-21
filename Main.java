import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SecretariaSalud secretaria = new SecretariaSalud();
        
        System.out.println("--- REGISTRO DE PACIENTES ---");
        Paciente paciente1 = new Paciente("P001", "Gómez", "Ana", "Femenino", "Calle 10 #20", "Dolor de cabeza", "Clínica San Juan", "Dr. Pérez", "2025-09-21");
        Paciente paciente2 = new Paciente("P002", "Pérez", "Carlos", "Masculino", "Carrera 5 #15", "Revisión general", "Hospital Central", "Dra. Rodríguez", "2025-09-21");
        secretaria.registrarPaciente(paciente1);
        secretaria.registrarPaciente(paciente2);
        
        System.out.println("\n--- REGISTRO DE MÉDICOS ---");
        Medico medico1 = new Medico("M001", "Pérez", "Juan", "Masculino", "Av. Principal #30", "Medicina General", "MP001");
        Medico medico2 = new Medico("M002", "Rodríguez", "Laura", "Femenino", "Calle 8 #12", "Pediatría", "MP002");
        secretaria.registrarMedico(medico1);
        secretaria.registrarMedico(medico2);
        
        System.out.println("\n--- CREACIÓN DE CENTROS DE SALUD ---");
        Clinica clinicaSanJuan = new Clinica("Clínica San Juan", "Calle 10", "Nivel 2", true);
        Hospital hospitalCentral = new Hospital("Hospital Central", "Carrera 5", "Nivel 3", 500, true);
        PuestoSalud puestoDelBarrio = new PuestoSalud("Puesto de Salud del Barrio", "Calle 50", true, "8am - 4pm");
        
        System.out.println("\n--- REGISTRO DE ATENCIONES ---");
        ServicioAtencion atencion1 = new ConsultaExterna("2025-09-21", paciente1, medico1, clinicaSanJuan);
        secretaria.registrarAtencion(atencion1);

        ServicioAtencion atencion2 = new Urgencias("2025-09-21", paciente2, medico2, hospitalCentral, "accidente");
        secretaria.registrarAtencion(atencion2);
        
        ServicioAtencion atencion3 = new Vacunacion("2025-09-21", paciente1, medico1, puestoDelBarrio, "COVID-19", "Refuerzo");
        secretaria.registrarAtencion(atencion3);
        
        System.out.println("\n--- CONSULTAS ---");
        System.out.println("Costos totales de todas las atenciones:");
        secretaria.calcularCostosTotales();
        
        System.out.println("\nBúsqueda de atenciones para 'Ana Gómez':");
        secretaria.buscarAtencionesPorPaciente("Ana Gómez");
    }
}