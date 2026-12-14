package EstacionRecargaElectrica;

import java.util.Random;
import java.util.Scanner;


public class Main {
    public static int contadorEstaciones = 0;
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double precioKWh = 0.79;
        Random random = new Random();

        EstacionRecarga estacionRecarga1 = new EstacionRecarga();
        estacionRecarga1.setId(++contadorEstaciones);
        estacionRecarga1.setPreciokWh(precioKWh);
        estacionRecarga1.setEnergiaDisponible(random.nextInt(500,2000));

          EstacionRecarga estacionRecarga2 = new EstacionRecarga();
        estacionRecarga2.setId(++contadorEstaciones);
          estacionRecarga2.setPreciokWh(precioKWh);
        estacionRecarga2.setEnergiaDisponible(random.nextInt(500,2000));

        EstacionRecarga[] arrayEstacionRecarga = new EstacionRecarga[10];
        for (int i = 0; i < 10; i++) {
            arrayEstacionRecarga[i] = new EstacionRecarga();
            arrayEstacionRecarga[i].setId(++contadorEstaciones);
            arrayEstacionRecarga[i].setPreciokWh(precioKWh);
            arrayEstacionRecarga[i].setEnergiaDisponible(random.nextInt(500,2000));
    
        }
        VehiculoElectrico vehiculoElectricoTesla = new VehiculoElectrico("2345 KIL", 200,random.nextInt(10,70));


         VehiculoElectrico vehiculoElectricoBYD = new VehiculoElectrico("6789 BIL", 150,random.nextInt(10,70));

        System.out.println(vehiculoElectricoTesla + " llega a repostar a " + estacionRecarga2);

        System.out.println("¿Cuánto quieres cargar?");
        int peticionCarga = Integer.parseInt(scanner.nextLine());
        
        estacionRecarga2.cargar (vehiculoElectricoTesla, peticionCarga);

        System.out.println("Carga finalizada" + vehiculoElectricoTesla);
        
        
        
        scanner.close();



    }
}
