import java.util.Arrays;
import java.util.Collections;

public class arrayMostra {
    public static void main(String[] args) {
        Integer[] numeros = {8, 3, 10, 2, 5};
        System.out.println(Arrays.toString(numeros));

        Arrays.sort(numeros, Collections.reverseOrder());
        System.out.println(Arrays.toString(numeros));

    }
}
