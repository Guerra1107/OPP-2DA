
package eva2_6_herencia;
class EmpleadoBase extends Empleado {
    private int baseId;
public EmpleadoBase(int baseId, String nombre, String apellido, String nEmpleado, double salario) {
        super(nombre, apellido, nEmpleado, salario);
        this.baseId = baseId;
    }
    @Override
    public String toString() {
        return "[Base " + baseId + "] " + super.toString();
    }
}
