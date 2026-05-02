
package eva2_6_herencia;
public class EVA2_6_HERENCIA {
public static void main(String[] args) {
      Empleado empleado = new Empleado ("David","Guerra", "2468", 1000);
      System.out.println(empleado);
      EmpleadoBase empleadobase = new EmpleadoBase (45,"David", "Guerra", "56789", 1400);
      System.out.println(empleadobase);
      EmpleadoHonorarios empleadohono = new EmpleadoHonorarios (50, "David", "Guerra","1234", 2600);
      System.out.println(empleadohono);
    }
}
