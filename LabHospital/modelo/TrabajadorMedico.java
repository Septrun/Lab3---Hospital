package modelo;

public abstract class TrabajadorMedico {
    private String idEmpleado;
    private String nombreCompleto;
    private String departamentoAsignado;
    private int edadExperiencia;
    protected double salarioBase;

    public TrabajadorMedico(String idEmpleado, String nombreCompleto, String departamentoAsignado, int edadExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.departamentoAsignado = departamentoAsignado;
        this.edadExperiencia = edadExperiencia;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Depto: %s | Exp: %d años | Base: %.2f",
                             idEmpleado, nombreCompleto, departamentoAsignado, edadExperiencia, salarioBase);
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public String getDepartamentoAsignado() {
        return departamentoAsignado;
    }
    public int getEdadExperiencia() {
        return edadExperiencia;
    }
    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase; 
    }
    public void setDepartamentoAsignado(String departamentoAsignado) {
        this.departamentoAsignado = departamentoAsignado; 
    }
    public void setEdadExperiencia(int edadExperiencia) {
        this.edadExperiencia = edadExperiencia; 
    }
}