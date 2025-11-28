import java.util.Scanner;
	public class ejer13{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int alumnos[][]= new int [3][4];
	int nivel,idioma;
	for(int j=0;j<12;j++){
		System.out.println("Estudiante :" + (j+1));
		System.out.println("Escoge tu nivel 0=basico 1=medio 2=perfeccionamiento");
		nivel = sc.nextInt();
		System.out.println("Escoge tu idioma 0=Inglés, 1 = Francés, 2 = Alemán y 3 = Ruso");
		idioma = sc.nextInt();
		alumnos[nivel][idioma]++;
	}
	System.out.println("\n\tTABLA DELOS 12 ALUMNOS");
	for(int j =0; j<3;j++){
		for(int i=0;i<4;i++){
			System.out.print(alumnos[j][i] +  "  ");
	 }
	}
	System.out.println();

 }
}




