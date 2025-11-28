import java.util.Scanner;
public class ejer6{
    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int l=0,reprovados=0,aprovados=0;
            int j=0;
            int multiplicacion=0;
            
        for (l=0;l<5;l++){
             System.out.println("COLOCA TU CALIFICACION ");
            j=sc.nextInt();
            multiplicacion = multiplicacion + j;
            
            if (j>6)
            {aprovados++;
            }else{reprovados++;
            }       
        }
       double promedio = multiplicacion/5;
       System.out.print("Esta es la cantidd de aprovados: " + aprovados + "\nEsta es la cantidad de reprovados: " + reprovados + "\nEste es el promedio del grupo" + promedio);
    }
}