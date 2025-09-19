package compuwork;
import java.time.LocalDate;
import models.*;

public class CompuWork {
    public static void main(String[] args) {
        
        // Creación de departamentos
        Departamento dep1 = new Departamento("Recursos Humanos", "Departamento de recursos humanos");
        Departamento dep2 = new Departamento("TI", "Departamento de Tecnologías de la Información");
        Departamento dep3 = new Departamento("Servicio y Soporte al Cliente", "Departamento de Servicio y Soporte al cliente");

        // Creación de empleados
        EmpleadoPermanente emp1 = new EmpleadoPermanente("Jesus Gonzalez", "Profesional en Servicio y Soporte al Cliente", 1700000, LocalDate.now());
        EmpleadoPermanente emp2 = new EmpleadoPermanente("Andres Lopez", "Ingeniero DevOps", 9000000, LocalDate.now());
        EmpleadoPermanente emp3 = new EmpleadoPermanente("Carolina Zapata", "Gerente de Talento Humano", 5000000, LocalDate.now());
        EmpleadoTemporal emp4 = new EmpleadoTemporal("Andres Castañeda", "Especialista QA", 2900000, LocalDate.now(), LocalDate.parse("2026-09-18"));
                
        // Imprimir descripción del empleado
        System.out.println(emp1.getDescripcionEmpleado());
        System.out.println(emp2.getDescripcionEmpleado());
        System.out.println(emp4.getDescripcionEmpleado());
        
        // Agregar empleados a un departamento
        dep2.agregarEmpleado(emp2);
        dep3.agregarEmpleado(emp1);
        dep1.agregarEmpleado(emp3);
        dep2.agregarEmpleado(emp4);
        
        System.out.println("Empleados en " + dep1.getNombre() + ": \n" + dep2.listarEmpleados());
        System.out.println("Empleados en " + dep2.getNombre() + ": \n" + dep2.listarEmpleados());
        System.out.println("Empleados en " + dep3.getNombre() + ": \n" + dep3.listarEmpleados());
        
        // Eliminar empleado de un departamento
        dep2.eliminarEmpleado(2);
        
        System.out.println("Lista de empleados: " + dep2.listarEmpleados());
        // Generación de reportes de desempeño
       
        ReporteDesempeño rep1 = new ReporteDesempeño(LocalDate.now(), emp1, 4.5);
        ReporteDesempeño rep2 = new ReporteDesempeño(LocalDate.now(), emp4, 3.8);

        rep1.mostrarReporte();
        rep2.mostrarReporte();
    }
    
}
