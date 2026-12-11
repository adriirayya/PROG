public class Eje8 {
    public static void main(String[] args) {
        int [] ar = {2,4,3,12};
        int pares = 0;
        int impares = 0;
        for (int i = 0; i < ar.length; i++) {

            if ( ar[i] % 2 == 0) {
                System.out.println("Par");
                pares++;
            } else {
                System.out.println("Impar");
                impares++;
            }
            
        }
    }
}
