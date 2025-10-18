package modelo;

public class Radiologo extends TrabajadorMedico {
    private String equiposCertificados;
    private double tarifaPorEstudio;
    private int estudiosRealizados;

    public Radiologo(String id, String nombre, String departamento, int edad, double salarioBase, String equiposCertificados, double tarifaPorEstudio) {
        super(id, nombre, departamento, edad, salarioBase);
        this.equiposCertificados = equiposCertificados;
        this.tarifaPorEstudio = tarifaPorEstudio;
        this.estudiosRealizados = 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (estudiosRealizados * tarifaPorEstudio);
    }

    @Override
    public String toString() {
        return "Radiólogo / " + super.toString() +
               String.format(" | Equipos Cert.: %s | Estudios/Mes: %d | Tarifa: %.2f", equiposCertificados, estudiosRealizados, tarifaPorEstudio);
    }

    public double getTarifaPorEstudio() {
        return tarifaPorEstudio; 
    }
    public void setTarifaPorEstudio(double tarifaPorEstudio) {
        this.tarifaPorEstudio = tarifaPorEstudio; 
    }
    public void setEstudiosRealizados(int estudiosRealizados) {
        this.estudiosRealizados = estudiosRealizados; 
    }
}