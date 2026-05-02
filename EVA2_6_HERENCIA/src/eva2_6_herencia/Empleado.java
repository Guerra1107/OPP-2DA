
package eva2_6_herencia;
class Empleado extends Persona {
    private String nEmpleado;
    private double salario;
 public Empleado(String nombre, String apellido, String nEmpleado, double salario) {
        super(nombre, apellido);
        this.nEmpleado = nEmpleado;
        this.salario = salario;
    }
@Override
    public String toString() {
        return super.toString() + ", No. Empleado: " + nEmpleado + ", Salario: $" + salario;
    }
}