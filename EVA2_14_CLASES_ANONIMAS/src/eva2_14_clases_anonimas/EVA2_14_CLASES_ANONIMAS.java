package eva2_14_clases_anonimas;
public class EVA2_14_CLASES_ANONIMAS {
    public static void main(String[] args) {
    Prueba prueba = new Prueba() {
            @Override
    public void mostrarMensaje() {
            System.out.println("Hola mundo!!");
            }
        }; 
    prueba.mostrarMensaje();
    }
}
interface Prueba {
    void mostrarMensaje();
}