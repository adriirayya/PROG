
import java.util.Scanner;

public class Repaso {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce la altura del triangulo: ");
        int altura = Integer.parseInt(scanner.nextLine());

        for (int base = altura; base >= 1; base--) {
            int espacios = altura - base;
            int asteriscos = 2 * base - 1;

            System.out.print(" ".repeat(espacios));
            System.out.print("*".repeat(asteriscos));
            System.out.println(" ".repeat(espacios));
        }
        scanner.close();
    }
}
