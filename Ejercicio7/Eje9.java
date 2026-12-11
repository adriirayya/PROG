
import java.util.Random;

public class Eje9 {
    public static void main(String[] args) {
        int array[] = new int[20];
        Random random = new Random();
        int contPositivo = 0;
        int contNegativo = 0;
        int contCeros = 0;
        random.nextInt(101);

        for (int i = 0; i<20; i++) {
            int numero = random.nextInt(101) - 50;
            System.out.println(numero + " ");

            if (numero > 0) {
                contPositivo++;
            } else if (numero < 0) {
                contNegativo++;
            } else {
                contCeros++;
            }

        }

        System.out.println("positivos: " + contPositivo);
        System.out.println("negativos: " + contNegativo);
        System.out.println("ceros :" + contCeros);
       
    }
}
