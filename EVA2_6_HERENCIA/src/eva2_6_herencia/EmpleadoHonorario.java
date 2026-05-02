
package eva2_6_herencia;
class EmpleadoHonorarios extends Empleado {
    private int bono;

    public EmpleadoHonorarios(int bono, String nombre, String apellido, String nEmpleado, double salario) {
        super(nombre, apellido, nEmpleado, salario);
        this.bono = bono;
    }
    @Override
    public String toString() {
        return "[Honorarios Bono: " + bono + "] " + super.toString();
    }
}