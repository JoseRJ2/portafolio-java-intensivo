public class EjemploMetodosString {
    public static void main(String[] args){
        String nombre = "Jose Guadalupe";

        System.out.println("nombre.lenght() = " + nombre.length());
        System.out.println("nombre.toUpperCase() = " + nombre.toUpperCase());
        System.out.println("nombre.toLowerCase() = " + nombre.toLowerCase());
        //compara contenido
        System.out.println("nombre.equals(\"jose guadalupe\") = " + nombre.equals("jose guadalupe"));
        System.out.println("nombre.equals(\"jose guadalupe\") = " + nombre.equals("Jose Guadalupe"));
        //compara orden lexicografico si el resultado es 0 son exactamente las mismas cadenas,
        System.out.println("nombre.compareTo(\"Jose Guadalupe\") = " + nombre.compareTo("Jose Guadalupe"));
        System.out.println("nombre.compareTo(\"jose guadalupe\") = " + nombre.compareTo("jose guadalupe"));
        //compara sin importar mayusculas o minusculas
        System.out.println("nombre.equalsIgnoreCase(\"jose guadalupe\") = " + nombre.equalsIgnoreCase("jose guadalupe"));
        System.out.println("nombre.compareToIgnoreCase(\"jose guadalupe\") = " + nombre.compareToIgnoreCase("jose guadalupe"));
        //retorna la letra indicada segun el indice de la cadena
        System.out.println("nombre.charAt(0) = " + nombre.charAt(0));
        System.out.println("nombre.charAt(nombre.length() - 1) = " + nombre.charAt(nombre.length() - 1));
        //retorna una subcadena dentro de la cadena original
        System.out.println("nombre.substring(1) = " + nombre.substring(1));
        System.out.println("nombre.substring(0, 4) = " + nombre.substring(0, 7));
        System.out.println("nombre.substring(nombre) = " + nombre.substring(nombre.length() - 3));

        String palabra = "SuperMegaTrabalenguas";
        System.out.println("palabra.replace('e', '-') = " + palabra.replace('e', '-'));
        //no se modifica la referencia, se crea otra instancia
        System.out.println("palabra= " + palabra);
        //retorna la el indice de la primera o ultima incidencia de ese caracter (solo funciona con caracteres)
        System.out.println("palabra.indexOf('u') = " + palabra.indexOf('u'));
        System.out.println("palabra.lastIndexOf('u') = " + palabra.lastIndexOf('u'));
        //retorna un booleano si la palabra contiene un caracter o una subcadena
        System.out.println("palabra.contains(\"Super\") = " + palabra.contains("Super"));
        System.out.println("palabra.contains(\"S\") = " + palabra.contains("S"));
        //retorna un booleano si la cadena empieza o termina con el prefijo que se pasa como parametro
        System.out.println("palabra.startsWith(\"Su\") = " + palabra.startsWith("Su"));
        System.out.println("palabra.endsWith(\"guas\") = " + palabra.endsWith("guas"));
        
        String palabraConEspacio = " palabra   ";
        System.out.println(palabraConEspacio);
        System.out.println(palabraConEspacio.trim());
    }
}
