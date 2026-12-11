
import java.util.Arrays;

public class Arrayy {
public static void main(String[] args) {
    int[] numero = new int [5];
    int bucle = 0;
    int valor = 10;
    for (int i = 1; i <= numero.length; i++) {
        numero[i-1] = 10*i;
    }
    System.out.println("longitud = " + numero.length);
    System.out.println("Numeros to string = " + Arrays.toString(numero));
    for (int i = 0; i < numero.length; i++) {
        System.out.println(i + " = " + numero[i] + " ");
    }
    
} 
}
