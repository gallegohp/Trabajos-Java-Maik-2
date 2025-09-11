package trabajo2;

import java.util.Scanner;

public class ejercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String palabraSecreta = "java";
        String intentoUsuario = "";

        while (!intentoUsuario.equals(palabraSecreta)) {
            System.out.print("Adivina la palabra: ");
            intentoUsuario = scanner.nextLine().toLowerCase();
        }

        System.out.println("¡Correcto!");
        scanner.close();

    }
}
