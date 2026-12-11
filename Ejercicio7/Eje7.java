public class Eje7 {
    public static void main(String[] args) {
        int [] ar = {2,3,5,6};
        if (ar.length == 0) {
            System.out.println("Array vacío");
        }
        int max = ar[0], min = ar[0], posMax = 0, posMin = 0;
        for (int i = 1; i < ar.length; i++) {

            if (ar[i] > max) {
                max = ar[i];
                posMax = i;
            }
            if ( ar[i] < min) {
                min = ar[i];
                posMin = i;
            }
                
            
        }

    }
}
