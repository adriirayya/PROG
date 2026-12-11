import java.util.Arrays;
import  java.util.Scanner;
public class Eje5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int [5];
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
        System.out.println("Introduce un valor " + (i+1) + ": " );
        array[i] = Integer.parseInt(scanner.nextLine());
      
        
            } 
            System.out.println(Arrays.toString(array));
            for (int i = 0; i < array.length; i++) {
                suma += array[i];
            }
            System.out.println("Suma: " + suma);
            System.out.println("Media: " + (suma/array.length));

            

       scanner.close();
    }
}