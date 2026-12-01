import java.util.Locale;

public class EjemploValidadString {
    public static void main(String[] args){
        String cadena = null;
        boolean esNull = cadena == null;

        System.out.println("esNull = " + esNull);
        if(esNull){
            cadena = "";
        }

        boolean esVacio = cadena.isEmpty();
        System.out.println("ya no es null per esVacio = " + esVacio);
        if(esVacio){
            cadena = " ";
        }

        boolean esEspacio = cadena.isBlank();
        System.out.println("ya noEsVacio pero esEspacio = " + esEspacio);
        if(esEspacio){
            cadena = "La cadena esta en mayusculas";
        }

        System.out.println("cadena mayusculas = " + cadena.toUpperCase());
    }
}
