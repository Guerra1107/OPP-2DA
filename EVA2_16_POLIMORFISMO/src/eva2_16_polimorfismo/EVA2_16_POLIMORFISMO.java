
package eva2_16_polimorfismo;

public class EVA2_16_POLIMORFISMO {
public static void main(String[] args) {
        Empleado[] emps = new Empleado[5];
        emps[0] = new Empleado("David", "XXXX", 19, 1);
        emps[1] = new Empleado("Cristian", "XXXX", 69, 4);
        emps[2] = new Empleado("Omar", "XXXX", 39, 3);
        emps[3] = new Empleado("José", "XXXX", 59, 2);
        emps[4] = new Empleado("Pablo", "XXXX", 69, 0);
        Clientes[] cli = new Clientes[5];
        cli[0] = new Clientes("David", "XXXX", 69, "dfdfss");
        cli[1] = new Clientes("Cristian", "XXXX", 69, "dfdfss");
        cli[2] = new Clientes("Omar", "XXXX", 69, "dfdfss");
        cli[3] = new Clientes("José", "XXXX", 69, "dfdfss");
        cli[4] = new Clientes("Pablo", "XXXX", 69, "dfdfss");
        System.out.println("REPORTE DE EMPLEADOS-------------------");
        generarReportes(emps);
        System.out.println("REPORTE DE CLIENTES-------------------");
        generarReportes(cli);
    }
    public static void generarReportes(Persona[] personas){
        for (int i = 0; i<5; i++){
            personas[i].imprimirDatos();
        }
    }   
}
