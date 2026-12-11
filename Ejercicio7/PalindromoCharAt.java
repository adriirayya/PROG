public class PalindromoCharAt {
    public static void main(String[] args) {
        String palabra = "oso";
        boolean esPalindromo = true;

        for (int i = 0; i < palabra.length() / 2; i++) {
            int opuesto = palabra.length() - 1 - i;

            if (palabra.charAt(i) != palabra.charAt(opuesto)) {
                esPalindromo = false;
                break;
            }
        }

        if (esPalindromo) {
            System.out.println("Es palindromo");
        } else {
            System.out.println("No es palindromo");
        }
    }
}
