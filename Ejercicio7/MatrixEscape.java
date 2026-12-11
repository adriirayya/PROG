import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class MatrixEscape {
    public static final int TRINITY = 3;
     public static final int SMITH = -1;
      public static final int BROWN = -2;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int[] array = new int[10];

        //Rellenar matrix con personajes

        boolean estaTrinity = false;
        for (int i = 0; i < array.length; i++) {
        
        array[i] = random.nextInt(10);
            if (estaTrinity && array[i] == TRINITY) {
                i--;
                continue;
            }
            if (array[i] == TRINITY) {
                estaTrinity = true;
            }
        }
        if (!estaTrinity) {
            int iRandom = random.nextInt(10);
            array[iRandom] = TRINITY;
        }
              System.out.println("Matrix: " + Arrays.toString(array));
        //Introducir agentes
        while (true) {
            int iRandom2 = random.nextInt(10);
            if (array[iRandom2] != SMITH);
            break;
        }
        while (true) {
            int iRandom1 = random.nextInt(10);
            if (array[iRandom1] != TRINITY && array[iRandom1] != SMITH) {
                array[iRandom1] = BROWN;
                break;
            }

        }
   
        }
    }
    

