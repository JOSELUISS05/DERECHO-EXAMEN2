import java.util.Scanner;
public class ejer15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String pais[] = new String[4];
        double temp[][] = new double[4][3];
        double media[] = new double[4];

        for(int j=0; j<4; j++){
            System.out.println("Ingresa el nombre del pais " + (j+1));
            pais[j] = sc.next();
            for(int l=0; l<3; l++){
                System.out.println("Temperatura del mes " + (l+1) + " para " + pais[j]);
                temp[j][l] = sc.nextDouble();
                media[j] = media[j] + temp[j][l];
            }
            media[j] = media[j] / 3;
        }

        System.out.println("\nPAISES Y TEMPERATURAS REGISTRADAS");
        for(int j=0; j<4; j++){
            System.out.print(pais[j] + "\t");
            for(int l=0; l<3; l++){
                System.out.print(temp[j][l] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nTEMPERATURA MEDIA TRIMESTRAL");
        for(int j=0; j<4; j++){
            System.out.println(pais[j] + ": " + media[j]);
        }

        double mayor = media[0];
        String paisMayor = pais[0];
        for(int j=1; j<4; j++){
            if(media[j] > mayor){
                mayor = media[j];
                paisMayor = pais[j];
            }
        }

        System.out.println("\nPAIS CON MAYOR TEMPERATURA MEDIA: " + paisMayor);
        System.out.println("Temperatura: " + mayor);
    }
}
