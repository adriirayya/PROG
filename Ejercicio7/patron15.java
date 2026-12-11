public class patron15 {
    public static void main(String[] args) {

 final int numero = 5;

 for (int i = numero; i >= 1; i--) {
 String fila = "";

 for (int j = 1; j <= numero; j++) {
 if (j > i) {
 fila += '*';
 } else {
 fila += j;
 }
 }

 System.out.println(fila);

 }
 }
}
