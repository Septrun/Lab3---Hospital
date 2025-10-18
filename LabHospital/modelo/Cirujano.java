package modelo;

public class Cirujano extends TrabajadorMedico {
    private String tiposOperaciones;
    private double horasCirugiaDisponibles;
    private double bono;
    private double horasCirugiaRealizadas;
    private static final double PagoHora = 3500.0;

    public Cirujano(String id, String nombre, String departamento, int edad, double salarioBase,
                    String tiposOperaciones, double horasDisp, double bonoExtra) {
        super(id, nombre, departamento, edad, salarioBase);
        this.tiposOperaciones = tiposOperaciones;
        this.horasCirugiaDisponibles = horasDisp;
        this.bono = bonoExtra;
        this.horasCirugiaRealizadas = 0.0;
    }


    public double calcularSalario() {
        return salarioBase + (horasCirugiaRealizadas * PagoHora) + bono;
    }

    @Override
    public String toString() {
        return "Cirujano (" + tiposOperaciones + ") / " + super.toString() +
               String.format(" | Horas Cirugía: %.1f | Bono Riesgo: %.2f", horasCirugiaRealizadas, bono);
    }

    public double getBono() { 
        return bono; 
    }
    public double getHorasCirugiaDisponibles() {
         return horasCirugiaDisponibles; 
    }
    public void setBono(double bono) { 
        this.bono = bono; 
    }
    public void setHorasCirugiaRealizadas(double horasCirugiaRealizadas) {
        this.horasCirugiaRealizadas = horasCirugiaRealizadas; 
    }
}