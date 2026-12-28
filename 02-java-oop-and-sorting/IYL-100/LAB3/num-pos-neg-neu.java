package numeropostivo;
import java.util.Scanner;
public class numPosNegNeu{

     public static void main(String[] args) {
         Scanner leer = new Scanner(System.in);
         int b;
         System.out.println("INTRODUZCA EL NUMERO:");
        Scanner leer = new Scanner(System.in);
         b = leer.nextInt();
         if (b>0){
            System.out.println("EL NUMERO ES POSITIVO");
         }
         else{
             if(b<0){
                System.out.println("EL NUMERO ES NEGATIVO");
             }
             else{
                System.out.println("EL NUMERO ES NEUTRO");
             }
         }

        
    }
}