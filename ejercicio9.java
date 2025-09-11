package trabajo2;

import java.util.Scanner;

public class ejercicio9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = scanner.nextLine().toLowerCase();
        System.out.print("Letra a contar: ");
        char letraBuscada = scanner.next().toLowerCase().charAt(0);
        int cantidad = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == letraBuscada) {
                cantidad++;
            }
        }

        System.out.println("Aparece " + cantidad + " veces.");
        scanner.close();


    }
}
