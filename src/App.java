public class App {
    public static void main(String[] args) throws Exception {
        Estudiante est1 = new Estudiante("Juan", "Soloa", 20, "Licenciatura en comunicacion", 9);
        Estudiante est2 = new Estudiante("Maria", "Molina", 19, "Bioingenieria", 8.5);
        Estudiante est3 = new Estudiante("Zoe", "Brambilla", 23, "Ingenieria en Sistemas", 9.5);
        
        System.out.println("Nombre: " + est1.getNombre() +  " Promedio: " + est1.getPromedio());
        System.out.println("Nombre: " + est2.getNombre() + " Promedio: " + est2.getPromedio());
        System.out.println("Nombre: " + est3.getNombre() + " Promedio: " + est3.getPromedio());
        
    }
}
