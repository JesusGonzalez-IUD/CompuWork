package models;

import java.time.LocalDate;
import java.util.ArrayList;


public class EmpleadoPermanente extends Empleado {
    
    private ArrayList<String> beneficios;
    
    public EmpleadoPermanente(String nombre, String cargo, double salario, LocalDate fechaIngreso) {
        super(nombre, cargo, salario, fechaIngreso);
        this.beneficios = new ArrayList<>();
    }
    
    public ArrayList<String> getBeneficios() {
        return beneficios;
    }
    
    public void setBeneficios(ArrayList<String> beneficios) {
        this.beneficios = beneficios;
    }
    
    @Override
    public String getTipoEmpleado() {
        return "Permanente";
    }
    
    @Override
    public String toString() {
        return super.toString() + " (Permanente)";
    }
}
