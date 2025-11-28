import java.util.Scanner;

public class ejer9 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        double total = 0, promedio = 0;
        double calificacion[] = new double[6];

        for (int i = 0; i < 6; i++) {
            System.out.print("Ingresa la calificación del alumno " + (i + 1) + ": ");
            calificacion[i] = sc.nextDouble(); 

            total = total + calificacion[i];  
        }

        promedio = total / 6;

        System.out.println("\nCALIFICACIONES CAPTURADAS:");
        for (int i = 0; i < 6; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calificacion[i]);
        }

     
        System.out.println("\nPROMEDIO FINAL DEL GRUPO: " + promedio);
    }
}
