public class App {
    public static void main(String[] args) throws Exception {
    
        //llamar al metodo para imprimir el valor estático
        SistemaGestor.mostrarMaximo();

        //llamada al método de argumentos variables
        Reporte miReporte = new Reporte();

        miReporte.imprimirSecciones("Introducción reporte", "Desarrollo", "Conclusión");
    
        miReporte.imprimirSecciones();
    }
}
