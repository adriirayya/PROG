import java.util.Random;
import java.util.Scanner;

public class Eje10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[20];
         Random random = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100) + 1;
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        boolean seguir;
        do { 
            
         
        System.out.println("Introduce un número:");
        int buscado = Integer.parseInt(scanner.nextLine());

     boolean aparece = false;
        int primeraPosicion = -1;
            int cuantasVeces = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                primeraPosicion = i;
                aparece = true;
                break;
            }
        }
         if (aparece) {
    System.out.println("El número aparece en la posición " + primeraPosicion);
    System.out.println("Aparece un total de " );
    } else {
    System.out.println("El número no aparece en el array.");
    }
    System.out.println();

    System.out.println("¿Quieres seguir buscando? (s/n)");
    String respuesta = scanner.nextLine();
    seguir = respuesta.equalsIgnoreCase("s");



    }while (seguir);



        scanner.close();
    }
}
