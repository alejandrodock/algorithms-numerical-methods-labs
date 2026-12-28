package numeropositivo;//Clase numero positivo
import java.util.Scanner;// Funcion que permite la salida de datos

public class NumeroPar{

    public static void main(String[] args){
        int a;
        System.out.println("INTRODUZCA a: ");
        Scanner leer = new Scanner(System.in);
        num = leer.nextInt();
        if (a%2==0){
            System.out.println("EL NUMERO ES PAR");
        }
        else  {
            System.out.println("EL NUMERO ES IMPAR");
        }
    }
}