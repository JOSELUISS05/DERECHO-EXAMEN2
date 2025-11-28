import java.util.Scanner;
	public class ejer12{
	public static void main(String arg[]){
	Scanner sc= new Scanner(System.in);
	double dias[]=new double[7];
	int i=0;
	double ventatotal=0;
	for(i=0;i<7;i++){
		System.out.println("Escribe cuanto fue la venta de el dia " + (i+1));
		dias[i]=sc.nextDouble(); 
	}
	double mayor = dias[0];  
        int diaMayor = 1;
	for(i=0;i<7;i++){
		ventatotal=ventatotal+ dias[i];
		if(dias[i]>mayor){
		mayor=dias[i];
		diaMayor=i+1;
		}
	}
	System.out.println("Esta es la suma total de la semana" + ventatotal);
	System.out.println("Esta fue el corte de caja con mayor valor el dia: " + diaMayor + "fue de:" + mayor);








 }
}



