package trabajo2;

import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Número entero positivo: ");
        int numeroInicial = scanner.nextInt();

        for (int i = numeroInicial; i >= 1; i--) {
            System.out.print(i + " ");
        }

        System.out.println();
        scanner.close();

    }


}

