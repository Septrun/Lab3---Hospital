package modelo;

public class CitaMedica {
    private String idCita;
    private String nombrePaciente;
    private TrabajadorMedico medicoAsignado;
    private String fechaHoraProgramada;
    private String tipoCita;
    private String estadoActual;
    private String historialReagendamiento;

    public CitaMedica(String idCita, String nombrePaciente, TrabajadorMedico medicoAsignado, String fechaHora, String tipoCita) {
        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.medicoAsignado = medicoAsignado;
        this.fechaHoraProgramada = fechaHora;
        this.tipoCita = tipoCita;
        this.estadoActual = "Programada";
        this.historialReagendamiento = "La cita se creó a las: " + fechaHora + "\n";
    }

    @Override
    public String toString() {
        return String.format("CITA ID: %s | Pcte: %s | Médico: %s | Fecha: %s | Tipo: %s | ESTADO: %s",
                             idCita, nombrePaciente, medicoAsignado.getNombreCompleto(), fechaHoraProgramada, tipoCita, estadoActual);
    }

    public String getIdCita() {
         return idCita;
    }
    public String getNombrePaciente() {
         return nombrePaciente;
    }
    public TrabajadorMedico getMedicoAsignado() {
         return medicoAsignado;
    }
    public String getFechaHoraProgramada() {
         return fechaHoraProgramada;
    }
    public String getEstadoActual() {
         return estadoActual;
    }
    public String getHistorialReagendamiento() {
         return historialReagendamiento; 
    }

    public void setEstadoActual(String estadoActual) {
        this.estadoActual = estadoActual;
    }
    public void setFechaHoraProgramada(String fechaHoraProgramada) {
        this.fechaHoraProgramada = fechaHoraProgramada;
    }
    public void appendHistorial(String nuevoRegistro) {
        this.historialReagendamiento += nuevoRegistro;
    }
}