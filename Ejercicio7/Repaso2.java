
import java.util.Scanner;
//no se
public class Repaso2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduzca la altura del triangulo: ");
        int altura = Integer.parseInt(scanner.nextLine());

        for (int fila = 1; fila <= altura; fila++) {
            int espacios = altura - fila;
            System.out.print(" ".repeat(espacios));

            for (int columna = 1; columna <= fila; columna++) {
                if ((fila + columna) % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print("#");
                }
            }

            System.out.println();
        }
    }
}
