import java.util.Scanner;
public class ejer7{
    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int k=0;
            int j=0;
            int multiplicacion=0;
        System.out.println("COLOCA EL NUMERO ENTERO QUE DESEAS REALIZARLE SU TABLA DE MULTIPLICACION");
        j=sc.nextInt();
        
        for (k=1;k<11;k++){
                    multiplicacion = j*k;
            
            System.out.println(j + "x" + k + "=" + multiplicacion);
                }
       
    }
}