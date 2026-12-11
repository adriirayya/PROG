
import java.util.Arrays;



public class PosicionMayor {
    public static void main(String[] args) {
        int posicionMayor = 0;
        int[] numeros = {8,3,10,2,5};
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > numeros [posicionMayor]) {
                posicionMayor = i;
            }
        }
        System.out.println("NUMEROS: " + Arrays.toString(numeros));
        System.out.println("El numero mayor es: " + numeros[posicionMayor]);
        System.out.println("La posición que se encuentra es: " + posicionMayor);
    }
}
