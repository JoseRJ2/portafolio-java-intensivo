import java.util.Scanner;

public class ProgramaManejoDeNombres {
    public static void main(String[] args){
        String[] nombres = new String[3];
        Scanner scanner = new Scanner(System.in);
        String finals = "";
        char[] proceso;
        char mayuscula;

        for(int i = 0; i < 3; i++){
            System.out.println("Ingresa el nombre numero " + i + ":");
            nombres[i] = scanner.nextLine();
        }

        for(int j = 0; j < 3; j++){
            proceso = nombres[j].toCharArray();
            mayuscula = Character.toUpperCase(proceso[1]);
            finals = finals + mayuscula + "." + proceso[proceso.length - 2] + proceso[proceso.length -1];
            if(j != 2){
                finals = finals + "_";
            }
        }

        System.out.println("finals = " + finals);
    }
}
