package eva2_15_final;

public class EVA2_15_FINAL {
    public static void main(String[] args) {
        String valor = "Ejemplo de final";
        System.out.println("Valor: " + valor);
        Docente docente = new Docente();
        docente.imprimirDatos();
    }  
}
class Persona {
    public void imprimirDatos() {
        System.out.println("Soy una persona.");
    }
}
class Empleado extends Persona {
    @Override
    public void imprimirDatos() {
        System.out.println("Soy un empleado.");
    }
}
final class Docente extends Empleado {
    @Override
    public void imprimirDatos() {
        super.imprimirDatos(); // Llama al del Empleado
        System.out.println("Y soy un docente.");
    }
}