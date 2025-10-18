package controlador;

import modelo.*;
import java.util.ArrayList;
import java.util.List;

public class HospitalManager {
    private List<TrabajadorMedico> personalMedico;
    private List<CitaMedica> citasMedicas;

    public HospitalManager() {
        this.personalMedico = new ArrayList<>();
        this.citasMedicas = new ArrayList<>();
    }
    
    public void agregarPersonal(TrabajadorMedico trabajador) {
        this.personalMedico.add(trabajador);
    }
    
    public TrabajadorMedico buscarTrabajadorPorID(String id) {
        for (TrabajadorMedico t : personalMedico) {
            if (t.getIdEmpleado().equalsIgnoreCase(id)) {
                return t;
            }
        }
        return null;
    }

    public String generarReportePersonal() {
        StringBuilder sb = new StringBuilder();
        sb.append("Reporte del personal (" + personalMedico.size() + " Trabajadores)\n");
        for (TrabajadorMedico t : personalMedico) {
            sb.append(t.toString()).append("\n");
        }
        return sb.toString();
    }

    public String generarReportePagos() {
        StringBuilder sb = new StringBuilder();
        double pagoTotal = 0;
        sb.append("Reporte de pagos\n");

        for (TrabajadorMedico t : personalMedico) {
            double salario = t.calcularSalario();
            pagoTotal += salario;
            sb.append(String.format("ID: %s | Nombre: %s | Salario Neto: %.2f\n",
                    t.getIdEmpleado(), t.getNombreCompleto(), salario));
        }
        sb.append(String.format("\nPagos en el hospital: %.2f\n", pagoTotal));
        return sb.toString();
    }

    public void agregarCita(CitaMedica cita) {
        this.citasMedicas.add(cita);
    }
    
    public CitaMedica buscarCitaPorID(String id) {
        for (CitaMedica c : citasMedicas) {
            if (c.getIdCita().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public String reagendarCita(String idCita, String nuevaFechaHora) {
        CitaMedica cita = buscarCitaPorID(idCita);
        if (cita == null) {
            return "No se encontró la cita con el ID: " + idCita;
        }

        if (cita.getMedicoAsignado() instanceof Cirujano && nuevaFechaHora.contains("09:00")) {
             return "Esta hora ya está reservada para una cirugía, elija otra, por favor.";
        }

        String registroHistorial = String.format("Cita reagendada de %s a %s. Esto se debió a una emergencia.\n", cita.getFechaHoraProgramada(), nuevaFechaHora);
        cita.appendHistorial(registroHistorial);

        cita.setFechaHoraProgramada(nuevaFechaHora);
        cita.setEstadoActual("Cita reagendada");

        String notificacion = String.format("La cita con el ID %s con %s ha sido reagendada para el %s.", idCita, cita.getNombrePaciente(), nuevaFechaHora);
        
        return "El reagendamiento fue exitoso.\n" + notificacion;
    }

    public String generarHistorialReagendamientos(String idCita) {
        CitaMedica cita = buscarCitaPorID(idCita);
        if (cita == null) {
            return "Hubo un error, la cita no fue encontrada con ID " + idCita;
        }
        return "Historial de reagendamientos" + idCita + " ---\n" + cita.getHistorialReagendamiento();
    }

    public String generarReporteCitas() {
        StringBuilder sb = new StringBuilder();
        sb.append("Reporte de estado de las citas\n");
        
        for (CitaMedica c : citasMedicas) {
            sb.append(String.format("Cita ID: %s | Médico: %s | Estado: %s\n", c.getIdCita(), c.getMedicoAsignado().getNombreCompleto(), c.getEstadoActual()));
        }
        return sb.toString();
    }
}