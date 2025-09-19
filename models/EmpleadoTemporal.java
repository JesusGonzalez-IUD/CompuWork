package models;

import java.time.LocalDate;
import java.util.Date;

public class EmpleadoTemporal extends Empleado {

    private LocalDate fechaFinContrato;
    
    public EmpleadoTemporal(String nombre, String cargo, double salario, LocalDate fechaIngreso, LocalDate fechaFinContrato) {
        super(nombre, cargo, salario, fechaIngreso);
        this.fechaFinContrato = fechaFinContrato;
    }
    
    public LocalDate getFechaFinContrato() {
       return fechaFinContrato;
    }
    
    public void setFechaFinContrato(LocalDate fechaFinContrato) {
        this.fechaFinContrato = fechaFinContrato;
    }
    
    @Override
    public String getTipoEmpleado() {
        return "Temporal";
    }    
    
    @Override
    public String toString() {
        return super.toString() + " (Temporal)";
    }
}
