package models;

import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private static int contDepartamentos = 0;
    private int idDepartamento;
    private String nombre;
    private String descripcion;
    private List<Empleado> listaEmpleados;

    public Departamento(String nombre, String descripcion) {
        this.idDepartamento = ++contDepartamentos;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.listaEmpleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        
        if (empleado == null) {
            throw new IllegalArgumentException("Empleado nulo no puede ser asignado.");
        }
        
        if (listaEmpleados.contains(empleado)) {
            throw new IllegalStateException("El empleado ya está asignado a este departamento");
        }
        
        listaEmpleados.add(empleado);
        System.out.println("Empleado Agregado " + empleado.getNombre());
    }    
    
    public void eliminarEmpleado(int id) {
        listaEmpleados.removeIf(e -> e.getId() == id);
        System.out.println("Empleado eliminado con éxito");
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public List<Empleado> listarEmpleados() {
        return listaEmpleados;
    }
    
    public int getIdDepartamento() {
        return idDepartamento;
    }
}
