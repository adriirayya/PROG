public class Arraycapicuo {
    public static void main(String[] args) {
        int[] numeros = {10,20,30,20,1};
        for (int i = 0; i < numeros.length / 2; i++) {
    int opuesto = numeros.length - 1 - i;
    int auxiliar = numeros[i];
    numeros[i] = numeros[opuesto];
    numeros[opuesto] = auxiliar;
    if (numeros[opuesto] == numeros[i]) {
        System.out.println("Es capicuo");
    } else {
        System.out.println("No es capicuo");
        break;
    }
}
    }
}
