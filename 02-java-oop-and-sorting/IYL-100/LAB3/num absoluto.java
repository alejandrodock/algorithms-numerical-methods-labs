
import java.util.Scanner;
public class NumeroPostivo{

     public static void main(String[] args) {
         int num,res;
         System.out.println("INTRODUZCA EL NUMERO:");
        Scanner leer = new Scanner(System.in);
         num = leer.nextInt();
         if (num>0){
            System.out.println("EL NUMERO ES POSITIVO");
         }
         else{
             res = num*(-1);
             System.out.println("EL NUMERO ABSOLUTO ES:"+res);
             }
         }   
    }
}