package models;
import java.time.LocalDate;

public abstract class Empleado {
    private static int contIds = 0;
    private int id;
    private String nombre;
    private String cargo;
    private double salario;
    private LocalDate fechaIngreso;
    private String reporteDesempeño;

    public Empleado(String nombre, String cargo, double salario, LocalDate fechaIngreso) {
        this.id = ++contIds;
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
        this.fechaIngreso = fechaIngreso;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getReporteDesempeño() {
        return reporteDesempeño;
    }
    
    public String getDescripcionEmpleado() {
        return "El empleado " + nombre + " tiene el cargo de " + cargo + " con un salario de $" + salario;
    }
    
    // Método abstracto para implementar en subclases
    public abstract String getTipoEmpleado();
    
    @Override
    public String toString() {
        return "Empleado [ID=" + id +
           ", Nombre=" + nombre +
           ", FechaIngreso=" + fechaIngreso + "]";
    }
}
