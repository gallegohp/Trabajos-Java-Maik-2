package trabajo2;

import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Número para invertir: ");
        int numeroOriginal = scanner.nextInt();
        int numeroInvertido = 0;

        while (numeroOriginal != 0) {
            int digito = numeroOriginal % 10;
            numeroInvertido = numeroInvertido * 10 + digito;
            numeroOriginal = numeroOriginal / 10;
        }

        System.out.println("Invertido: " + numeroInvertido);
        scanner.close();


    }
    
}
