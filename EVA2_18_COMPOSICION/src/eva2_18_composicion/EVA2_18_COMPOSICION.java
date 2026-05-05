
package eva2_18_composicion;
public class EVA2_18_COMPOSICION {
    public static void main(String[] args) {
        
        Cliente cli = new Cliente("David", "Guerra", 19, "algun lugar", "Riberas", "32145", "Chihuahua", "Chihuhua");
        System.out.println(cli);
        Direccion direccion = new Direccion("Noriker", "Camino Real", "56469", "Chihuahua", "Chihuahua");
        cli.setDireccion(direccion);
        cli.setDireccion(direccion);
        System.out.println(cli);
    }
    
}
