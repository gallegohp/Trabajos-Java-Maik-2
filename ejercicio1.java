package trabajo2;
import java.util.Scanner;
public class ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.print("Ingrese los grados Celcius deseados");

        int gradosCelcius = scanner.nextInt();
        System.out.println("El valor en Fahrenheit es " + (gradosCelcius * 9 / 5 + 32));
        scanner.close();
    }
}
