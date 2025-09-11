package trabajo2;

import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Primer número: ");
        double primerNumero = scanner.nextDouble();
        System.out.print("Segundo número: ");
        double segundoNumero = scanner.nextDouble();
        System.out.print("Operación (+ - * /): ");
        char operacion = scanner.next().charAt(0);

        if (operacion == '+') {
            System.out.println("Resultado: " + (primerNumero + segundoNumero));
        } else if (operacion == '-') {
            System.out.println("Resultado: " + (primerNumero - segundoNumero));
        } else if (operacion == '*') {
            System.out.println("Resultado: " + (primerNumero * segundoNumero));
        } else if (operacion == '/') {
            if (segundoNumero != 0) {
                System.out.println("Resultado: " + (primerNumero / segundoNumero));
            } else {
                System.out.println("Error: división por cero");
            }
        }

        scanner.close();

    }

    }
