package trabajo2;
import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        float nota1, nota2, nota3,nota4,nota5;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese la nota de la primera asignatura: ");
        nota1 = scanner.nextFloat();
        
        System.out.print("Ingrese la nota de la segunda asignatura: ");
        nota2 = scanner.nextFloat();
        
        System.out.print("Ingrese la nota de la tercera asignatura: ");
        nota3 = scanner.nextFloat();
        
        System.out.print("Ingrese la nota de la cuarta asignatura: ");
        nota4 = scanner.nextFloat();
        
        System.out.print("Ingrese la nota de la quinta asignatura: ");
        nota5 = scanner.nextFloat();
        
        scanner.close();

        float promedio = (nota1+nota2+nota3+nota4+nota5)/5;
        
        System.out.println("El promedio es: " + promedio);
    
        System.out.println(promedio >= 3.0 ? "ganas tu notas" : "Reprueba tus notas");
        
        
    }   
}
