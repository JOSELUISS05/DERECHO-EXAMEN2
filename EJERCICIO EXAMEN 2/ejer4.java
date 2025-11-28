import java.util.Scanner;

public class ejer4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double saldobase=5000;
        char c = 's';
        double st=0;

        do {
            System.out.print("\tBIENVENIDO A EL CAJERO AUTOMATICO\nSU SALDO ES DE:" + saldobase + "\n\n\tQUE CANTIDAD DESEA RETIRAR EL DIA DE HOY\n");
            int retiro = sc.nextInt();  

            if(saldobase < retiro){
                System.out.print("SALDO INSUFICIENTE");
            } else if(retiro < saldobase){
                st= saldobase-retiro;
                System.out.print("ESTE ES TU SALDO ACTUAL" + st);
            } else {
                System.out.print("Opcion invalida.\n");
            }

            System.out.println("\nDesea volver a ejecutar alguna accion? (s/n): ");
            c = sc.next().charAt(0);

        } while(c == 's' || c == 'S');

        System.out.print("PROGRAMA TERMINADO");
    }
}
