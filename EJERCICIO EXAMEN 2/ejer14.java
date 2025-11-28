import java.util.Scanner;
	public class ejer14{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	String nombre[] = new String[4];
	double sueldos[][] = new double[4][3];
	double totales[] = new double[4];
	for(int j=0; j<4;j++){
	System.out.println("Ingrese el nombre de el empleado " + (j+1));
	nombre[j]= sc.next();
		for(int i=0;i<3;i++){
		System.out.println("INGRESA EL MONTO DEL MES" + (i+1));
		sueldos[j][i]=sc.nextDouble();
		totales[j]=totales[j]+sueldos[j][i];
		}
	}
	double totaltt =0;
	for(int j=0;j<4;j++){
	totaltt=totaltt+totales[j];
	}
	   System.out.println("\nTOTAL PAGADO EN 3 MESES: $" + totaltt);

	 double mayor = totales[0];
        String nombreMayor = nombre[0];

        for (int j = 1; j < 4; j++) {
            if (totales[j] > mayor) {
                mayor = totales[j];
                nombreMayor = nombre[j];
            }
        }

        System.out.println("\nEmpleado con mayor ingreso: " + nombreMayor);
        System.out.println("Ingreso total: $" + mayor);	



 }
}