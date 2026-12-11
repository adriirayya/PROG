public class posicioness {
    public static void main(String[] args) {
        int[] numeros = {10,20,30,40,50};
        int veces = 5;
        int ultimo = numeros[numeros.length - 1];
    for (int i = numeros.length - 1; i > 0; i--) {
        for (int j = 0; j < 10; i++) {
              numeros[i] = numeros[i - 1];
                 numeros[0] = ultimo;
  
                }
   
        }



    }
}
