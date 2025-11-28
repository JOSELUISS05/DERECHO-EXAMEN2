import java.util.Scanner;
public class ejer17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String atletas[][] = new String[5][4];
        double tiempos[] = new double[5];

        for(int j=0; j<5; j++){
            System.out.println("Nombre del atleta " + (j+1));
            atletas[j][0] = sc.next();
            System.out.println("Apellido:");
            atletas[j][1] = sc.next();
            System.out.println("Especialidad:");
            atletas[j][2] = sc.next();
            System.out.println("Tiempo registrado (s):");
            tiempos[j] = sc.nextDouble();
            atletas[j][3] = tiempos[j] + "";
        }

        double mejor = tiempos[0];
        int pos = 0;
        for(int j=1; j<5; j++){
            if(tiempos[j] < mejor){
                mejor = tiempos[j];
                pos = j;
            }
        }

        System.out.println("\nNOMBRE\tAPELLIDO\tESPECIALIDAD\tTIEMPO");
        for(int j=0; j<5; j++){
            System.out.println(atletas[j][0] + "\t" + atletas[j][1] + "\t\t" + atletas[j][2] + "\t\t" + atletas[j][3]);
        }

        System.out.println("\nMEJOR TIEMPO:");
        System.out.println(atletas[pos][0] + " " + atletas[pos][1] + " con " + mejor + " segundos");
    }
}
