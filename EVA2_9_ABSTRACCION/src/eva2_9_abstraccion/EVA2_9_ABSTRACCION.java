
package eva2_9_abstraccion;

public class EVA2_9_ABSTRACCION {


 public static void main(String[] args) {

        Cliente cli = new Cliente("David", "Guerra", 24, "Social");
        cli.imprimirDatos();
        Empleado emp = new Empleado("Cristian", "Reyes", 20, 980);
        emp.imprimirDatos();
    }
    
}
