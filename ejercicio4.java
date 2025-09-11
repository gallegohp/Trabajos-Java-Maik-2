package trabajo2;

import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" entero positivo: ");
        int numeroIngresado = scanner.nextInt();
        boolean esPrimo = true;

        if (numeroIngresado < 2) {
            esPrimo = false;
        }

        for (int divisor = 2; divisor < numeroIngresado; divisor++) {
            if (numeroIngresado % divisor == 0) {
                esPrimo = false;
            }
        }

        if (esPrimo) {
            System.out.println("Es primo");
        } else {
            System.out.println("No es primo");
        }

        scanner.close();


    }
}
