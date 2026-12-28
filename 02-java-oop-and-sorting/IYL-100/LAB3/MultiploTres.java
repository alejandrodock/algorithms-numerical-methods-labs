package multiplotres;
import java.util.Scanner;
public class MultiploTres{

     public static void main(String[] args) {
         Scanner leer = new Scanner(System.in);
         int n,mtres,mcinco;
         System.out.println("INTRODUZCA EL NUMERO:");
         n = leer.nextInt();
        mtres = n%3;
        mcinco =n%5;
         if (mtres==0 && mcinco!=0){
            System.out.println(n+"es multiplo de 3 pero no de 5");
         }
         else{
                System.out.println(n+" NO es multiplo de 3 ");
             
         }
        
    }
}