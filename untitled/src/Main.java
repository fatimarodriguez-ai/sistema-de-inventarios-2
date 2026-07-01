import java.util.Scanner;

//Libreria de String
import java.lang.String;

public class Main {
    public static void main(String [] args){

        //Variables
        int edad1 = 16;
        int edad2 = 25;
        String nombre1 = "Rebaca";
        String nombre2 = "Renata";
        float decimal = 3.14f;
        double pesok1 = 70.5;
        double pesok2 = 65.3;
        boolean esVerdadero = true;
        boolean esFalso = false;

        //condicionales
        // || OR O
        // && AND Y
        if(edad1 > 18 && edad2 > 18){
            System.out.println("Eres mayor de edad");
        }
        else if (pesok1 == 70.5 || pesok2 == 65.3){
            System.out.println("Tines un peso saludable");
        }
        else {
            System.out.println("Eres menor de edad");
        }

        //ciclo 0 bucle For
        for (int i = 0; i < 5; i++){
            System.out.println("Hola " + nombre1);
        }

        // Ciclo o Bucle while
        int contador = 0;
        while (contador < 5){
            System.out.println("Hola " + nombre2);
            contador++;
        }








    }
}