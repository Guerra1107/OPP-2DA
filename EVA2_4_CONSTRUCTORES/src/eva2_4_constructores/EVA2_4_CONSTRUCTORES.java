
package eva2_4_constructores;
public class EVA2_4_CONSTRUCTORES {
    public static void main(String[] args) {
        Empleado empleado = new Empleado(2600);
    }
}
class Persona {
public Persona() {
        System.out.println("Clase persona");
    }
}
class Empleado extends Persona {
    private int salario;
public Empleado() {
        super();
        System.out.println("Empleado: David Guerra");
    }
public Empleado(int salario) {
        super();
        this.salario = salario;
        System.out.println("Empleado: David Guerra. Salario: " + salario);
    }
}