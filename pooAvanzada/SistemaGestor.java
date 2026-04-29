/** Clase principal de un sistema de gestión */
public class SistemaGestor {
    /*En esta variable el static hace que pertenezca de forma "global" a todos los objetos que se instancien de esta clase,lo que quiere decir que no va a ocupar más que un lugar en la memoria. El final hace que no se pueda reasignar el valor ya definido */
    public static final int MAX_CONEXIONES = 10;
    
    
    public static void mostrarMaximo() {
        System.out.println(MAX_CONEXIONES);
    }//Método para mostrar el máximo de conexiones

}