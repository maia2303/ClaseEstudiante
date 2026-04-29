public class Reporte {

    public void generarReporte() {
        System.out.println("Reporte: ");
    }

    public String obtenerCuerpo() {
        return "CUERPO";

    }
    
    public void imprimirSecciones(String... secciones){
        System.out.println("REPORTE: \n");

        for(String seccion: secciones){
            System.out.println("Sección: " + seccion);
        }
        if (secciones.length == 0) {
            System.out.println("El reporte no tiene secciones.");
        }
    }
    
}
