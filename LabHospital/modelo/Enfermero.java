package modelo;

public class Enfermero extends TrabajadorMedico {
    private String tipoTurno;
    private String nivelCertificacion;
    private static final double BonificacionNoche = 5000.0;

    public Enfermero(String id, String nombre, String departamento, int edad, double salarioBase, String tipoTurno, String nivelCertificacion) {
        super(id, nombre, departamento, edad, salarioBase);
        this.tipoTurno = tipoTurno;
        this.nivelCertificacion = nivelCertificacion;
    }

    @Override
    public double calcularSalario() {
        if (tipoTurno.equalsIgnoreCase("Nocturno")) {
            return salarioBase + BonificacionNoche;
        }
        return salarioBase;
    }

    @Override
    public String toString() {
        return "Enfermero (" + nivelCertificacion + ") / " + super.toString() +
               " | Turno: " + tipoTurno;
    }

    public String getTipoTurno() {
        return tipoTurno; 
    }
    public void setTipoTurno(String tipoTurno) {
        this.tipoTurno = tipoTurno; 
    }
}