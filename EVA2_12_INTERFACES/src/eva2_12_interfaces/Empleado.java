
package eva2_12_interfaces;
public class Empleado extends Persona implements MostrarDatos{
    private String clave;
    public Empleado(){
        super();
        this.clave = "-Sin clave";
    }
    public Empleado(String nombre, String apellidos, String clave) {
        super(nombre, apellidos);
        this.clave = clave;
    }
    public String getClave() {
        return clave;
    }
    public void setClave(String clave) {
        this.clave = clave;
    }
    @Override
    public void imprimirDatos() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Apellidos: " + getApellidos());
        System.out.println("Calve: " + clave);
    }  
}
