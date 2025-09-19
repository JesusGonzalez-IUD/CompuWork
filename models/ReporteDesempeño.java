package models;

import java.time.LocalDate;

public class ReporteDesempeño {
    private static int contReporte = 0;
    private int idReporte;
    private LocalDate fecha;
    private Empleado empleado;
    private double puntaje;

    public ReporteDesempeño(LocalDate fecha, Empleado empleado, double puntaje) {
        this.idReporte = ++contReporte;
        this.fecha = fecha;
        this.empleado = empleado;
        this.puntaje = puntaje;
    }
    
    public String generarReporte() throws Exception {
        
        if (empleado == null) {
            throw new Exception("No se puede generar un reporte sin un empleado asignado");
        }
        
        return "Reporte #" + idReporte + " - " + empleado.getNombre() + "\nFecha: " + fecha + "\nPuntaje: " + puntaje;
    }
    
    public void mostrarReporte() {
        try {
            System.out.println(generarReporte());
        } catch (Exception e) {
            System.out.println("Error al generar el reporte: " + e.getMessage());
        }
    }
    
}
