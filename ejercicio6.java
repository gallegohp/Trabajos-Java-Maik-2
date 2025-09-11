package trabajo2;

import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Número: ");
        String numeroTexto = scanner.nextLine();
        int cantidadDigitos = numeroTexto.length();
        System.out.println("Dígitos: " + cantidadDigitos);
        scanner.close();


    }
}
