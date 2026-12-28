package sucesionpares;
import java.util.Scanner;
public class Sucesionpares {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
    int i,n, st=0;
    System.out.println("NOMBRE: IVAN ALEJANDRO MENDOZA MENDOZA");
    
    System.out.println("INTRODUZCA EL NUMERO DE TERMINOS DE SU SERIE:");
    n=leer.nextInt(); 
    for(i=1;i<=n;i++){
		System.out.print(2*i+" , ");
		st = st + 2*i;
	}
    System.out.println("LA SUMATORIA ES:"+ st); 
    }  
}