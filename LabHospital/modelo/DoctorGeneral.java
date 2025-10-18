package modelo;

public class DoctorGeneral extends TrabajadorMedico {
    private String especializacion;
    private int capacidadPacientesPorDia;
    private double tarifaConsulta;
    private int numeroConsultasRealizadas;

    public DoctorGeneral(String id, String nombre, String departamento, int edad, double salarioBase, String especializacion, int capacidad, double tarifa) {
        super(id, nombre, departamento, edad, salarioBase);
        this.especializacion = especializacion;
        this.capacidadPacientesPorDia = capacidad;
        this.tarifaConsulta = tarifa;
        this.numeroConsultasRealizadas = 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (numeroConsultasRealizadas * tarifaConsulta);
    }

    @Override
    public String toString() {
        return "Doctor General (" + especializacion + ") / " + super.toString() +
               String.format(" | Consultas/Mes: %d | Tarifa: %.2f", numeroConsultasRealizadas, tarifaConsulta);
    }

    public String getEspecializacion() {
        return especializacion; 
    }
    public double getTarifaConsulta() {
        return tarifaConsulta; 
    }
    public int getCapacidadPacientesPorDia() { 
        return capacidadPacientesPorDia;
    }
    public void setCapacidadPacientesPorDia(int capacidadPacientesPorDia) {
        this.capacidadPacientesPorDia = capacidadPacientesPorDia;
    }
    public void setTarifaConsulta(double tarifaConsulta) { 
        this.tarifaConsulta = tarifaConsulta;
    }
    public void setNumeroConsultasRealizadas(int numeroConsultasRealizadas) {
        this.numeroConsultasRealizadas = numeroConsultasRealizadas; 
    }
}