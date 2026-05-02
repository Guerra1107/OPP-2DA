
package eva2_5_herencia_ejemplo;

public class EVA2_5_HERENCIA_EJEMPLO {

    public static void main(String[] args) {
    Empleado empleado = new Empleado();
        empleado.setNombre("David");
        System.out.println("Nombre: " + empleado.getNombre());
        empleado.setClaveEmpleado(8989);
        System.out.println("----------------------");
        Proveedor prov = new Proveedor();
        prov.setNombre("Chuy");
        prov.setCredito(false);
        System.out.println("Nombre: "+ prov.getNombre());
        System.out.println("Credito: "+ prov.isCredito());
        System.out.println("--------------------");
        Cliente cli = new Cliente();
        cli.setNombre("Conchita");
        cli.setRazon("BOLILLO PAL SUSTO");
        System.out.println("Nombre: "+ cli.getNombre());
        System.out.println("Razon: "+ cli.getRazon());
        
    }
    
}
