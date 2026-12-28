package numeropositivo;//Clase numero positivo
import java.util.Scanner;// Funcion que permite la salida de datos

public class NumeroPositivo{

    public static void main(String[] args){
        int num, res;
        System.out.println("INTRODUZCA EL NUMERO: ");
        Scanner leer = new Scanner(System.in);
        num = leer.nextInt();
        if (num>0){
            System.out.println("EL NUMERO ES POSTIVO");
        }
        else  if{
            res=num*(-1);
            System.out.println("EL NUMERO ES ABSOLUTO");
        }
    }
}