import java.util.Scanner;
	public class ejer11{
	public static void main(String agrs[]){
	Scanner sc= new Scanner(System.in);
	int numeros[] = new int[8];
	int j=0;
	int contador=0;
	System.out.println("Escribe los numeros que deseas almacenar");
	for (j=0;j<8;j++){
	numeros[j] = sc.nextInt();
	}
	System.out.print("Cual numero deseas saber si esta almacenado?");
	int buscar = sc.nextInt();
	
	for (j = 0; j < 8; j++) {
   	 if (buscar == numeros[j]) {
        	System.out.println("SI ESTA ALMACENADO");
        	return;
   	 }
	}

	System.out.println("NO ESTA EN EL ALMACENAMIENTO");
	





 }
}


