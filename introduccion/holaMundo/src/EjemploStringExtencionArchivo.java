public class EjemploStringExtencionArchivo {
    public static void main(String[] args){
        String nombreArchivo = "metadatos.test.ts";
        int i = nombreArchivo.lastIndexOf('.');
        System.out.println("La extencion del archivo es: " + nombreArchivo.substring(i+1));
    }
}
