
package eva2_10_cuenta;

public class EVA2_10_CUENTA {
    public static void main(String[] args) {
      System.out.println("------Cuenta de ahorro--------");
        Cuenta_Ahorro C_Ahorro = new Cuenta_Ahorro(4500 ,4500);
        C_Ahorro.agregarSaldo(45);
        C_Ahorro.mostrarSaldo();
        System.out.println("------Cuenta normal--------");
        Cuenta_Corriente C_Cor = new Cuenta_Corriente(4500,4500);
        C_Cor.agregarSaldo(45);
        C_Cor.quitarSaldo(10);
        C_Cor.mostrarSaldo();
    }  
}