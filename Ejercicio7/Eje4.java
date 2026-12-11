import java.util.Arrays;
import  java.util.Scanner;
public class Eje4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int [5];

        for (int i = 0; i < array.length; i++) {
        System.out.println("Introduce un valor: ");
        array[i] = Integer.parseInt(scanner.nextLine());
      
        
            } 
            System.out.println(Arrays.toString(array));

            int[] inverso = new int[5];

            int longitud = array.length;
            for (int i = 0; i < longitud; i++) {
                inverso[i] = array[array.length-1-i];
            }
            System.out.println(Arrays.toString(inverso));


       scanner.close();
    }
}
