import java.util.Scanner;

public class ejer3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int adeudo = -1000;
        int adeudoo = 1000;
        char c = 's';

        do {
            System.out.print("ELIGE LA OPERACION QUE DESEAS REALIZAR \n1: CONSULTA \n2: PAGO DEL MES \n3: PAGO DEL ADEUDO \n4: SALIR\n");
            int j = sc.nextInt();  // <-- AQUÍ SE VUELVE A PEDIR LA OPCIÓN

            if(j == 1){
                System.out.print("La consulta de tu estado de cuenta es\n" + adeudo);
            } else if(j == 2){
                System.out.print("Este es su pago de mes\n" + adeudo);
            } else if(j == 3){
                System.out.print("Este es tu pago de adeudo \n" + adeudo);
            } else if(j == 4){
                System.out.print("HA SALIDO DEL PROGRAMA DE BANCO\n");
            } else {
                System.out.print("Opción inválida.\n");
            }

            System.out.println("\n¿Desea volver a ejecutar alguna acción? (s/n): ");
            c = sc.next().charAt(0);

        } while(c == 's' || c == 'S');

        System.out.print("PROGRAMA TERMINADO");
    }
}
