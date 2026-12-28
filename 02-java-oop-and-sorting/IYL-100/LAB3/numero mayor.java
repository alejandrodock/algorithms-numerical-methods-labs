package numeromayor;
import java.util.Scanner;
public class NUMEROMAYOR{

     public static void main(String[] args) {
         Scanner leer = new Scanner(System.in);
         int a,b;
         System.out.println("INTRODUZCA EL 1ER NUMERO:");
         a = leer.nextInt();
         System.out.println("INTRODUZCA EL 2DO NUMERO:");
         b = leer.nextInt();
         if (a==b){
            System.out.println("LOS NUMEROS SON IGUALES");
         }
         else{
             if(a>b){
                System.out.println(a+"ES EL NUMERO MAYOR");
             }
         }
        
    }
}