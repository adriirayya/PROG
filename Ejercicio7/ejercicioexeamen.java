
import java.util.Scanner;

public class ejercicioexeamen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        double min = 0.0;
        double max = 0.0;
        int cont = 0;
        int acum = 0;
        double MediaMovil = 0.0;
        double temp1 = 0.0;
        double temp2 = 0.0;
        double umbral = 0.0;
        double acumU = 0.0;
        int contU = 0;
        do { 
            System.out.println("""
                    ====================================
                         CONTROL DE TEMPERATURAS
                    ====================================
                    1. Registrar mediciones
                    2. Mostrar estadísticas
                    3. Consultar filtrado por umbral
                    4. Salir

                    Seleccione una opción:
                    """);
                    opcion = Integer.parseInt(scanner.nextLine());
                     switch (opcion){
            case 1 -> {
                boolean seguir = true;
                boolean primeraIter = true;
                while (seguir) { 
                    System.out.println("Intro. Temp: ");
                    double temp = Double.parseDouble(scanner.nextLine());
                    //calculos
                    if(cont == 0) {
                        max = temp;
                        min = temp;
                    }
                    acum += temp;
                    cont++;
                    
                    if (temp > max) {
                        max = temp;

                    }
                    if(temp < min) {
                        min = temp;
                    }
                    MediaMovil = (temp + temp1 + temp2)/3;
                    temp2 = temp1;
                    temp1 = temp;
                    if (temp > umbral) {
                        acumU += temp;
                        contU++;

                    }
                    System.out.println("¿Continuar? (S/N)");
                    seguir = "S".equalsIgnoreCase(scanner.nextLine());
                }

            }

            case 2 -> {


            }
            case 3 -> {
                System.out.println("Temperaturas por encima del Umbral: ");
                System.out.println(contU);
                System.out.println("Media de temperaturas por encima del umbral = " + (acumU/contU));

                


            }

            case 4 -> {
                System.out.println("Bye bye.");
                

            }
            default -> {

                System.out.println("¡Opción no valida!");
                
            }
        }
        } while (opcion !=4);
        




       
    }
}
