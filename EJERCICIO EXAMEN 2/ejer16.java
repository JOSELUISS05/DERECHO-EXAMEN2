import java.util.Scanner;
public class ejer16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ropa[][] = new String[3][3];

        for(int j=0; j<3; j++){
            System.out.println("Ingresa el nombre del articulo " + (j+1));
            ropa[j][0] = sc.next();
            System.out.println("Ingresa la talla:");
            ropa[j][1] = sc.next();
            System.out.println("Ingresa el color:");
            ropa[j][2] = sc.next();
        }

        System.out.println("\nARTICULO\tTALLA\tCOLOR");
        for(int j=0; j<3; j++){
            System.out.println(ropa[j][0] + "\t" + ropa[j][1] + "\t" + ropa[j][2]);
        }
    }
}
