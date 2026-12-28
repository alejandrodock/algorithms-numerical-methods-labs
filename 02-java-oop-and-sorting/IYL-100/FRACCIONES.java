package fracciones;
import java.util.Scanner;
public class FRACCIONES {

    public static void main(String[] args) {
        
        Scanner leer = new Scanner(System.in);
    int i,n,b=1,a;
    
    float t,st=0;
    System.out.println("NOMBRE: IVAN ALEJANDRO MENDOZA MENDOZA");
    System.out.println("INTRODUZCA EL NUMERO DE TERMINOS DE SU SERIE:");
    n=leer.nextInt(); 
    for(i=1;i<=n;i++){
        a = 2*i;
        b= b+2;
        t = (a/b);
		System.out.print(a+"/"+b+" , ");
		st = st + t;
	}
    System.out.println("LA SUMATORIA ES:"+ st); 
    }    
}
