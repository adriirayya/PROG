
import java.util.Arrays;
import java.util.Scanner;

public class Eje3 {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in); 

       int[] array = new int [5];

        for (int i = 0; i < array.length; i++) {
        System.out.println("Introduce un valor: ");
        array[i] = Integer.parseInt(scanner.nextLine());
            } 
            System.out.println(Arrays.toString(array));



       scanner.close();
    }
}