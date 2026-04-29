public class App {
    public static void main(String[] args) throws Exception {
        Estudiante est1 = new Estudiante("Juan", "Soloa", 20, "Licenciatura en comunicacion", 9);
        Estudiante est2 = new Estudiante("Maria", "Molina", 19, "Bioingenieria", 8.5);

        
        Estudiante est3 = new Estudiante();
        est3.setNombre("Zoe");
        est3.setApellido("Brambilla");
        est3.setEdad(23);
        est3.setCarrera("Ingenieria en Sistemas");
        est3.setPromedio(9.5);


        Estudiante[] estudiantes = {est1, est2, est3};

        for(int i = 0; i < estudiantes.length; i++) {
            System.out.println("Nombre: " + estudiantes[i].getNombre() + " | Promedio: " + estudiantes[i].getPromedio());
        }
    }
}
