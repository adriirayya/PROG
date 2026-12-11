
public class patron12 {
 public static void main(String[] args) {

 final int numero = 9;

 for (int i = 1; i <= numero; i++) {
 String fila = "";

 for (int j = 1; j <= numero; j++) {
 if (j > i) {
fila += '*';
 } else {
 fila += i;
 }
 }

 System.out.println(fila);
 }
 
 }
}

