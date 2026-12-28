import java.math.*;
public class ECUACION_SEGUNDO_GRADO{

     public static void main(String[] args) {

        Scanner leer=new Scanner (System.in);
        double disc = 0,a=0,b=0,c=0,x1=0,x2=0;
        System.out.println("INTRODUZCA EL VALOR DE A:");
        a = leer.nextDouble();
        System.out.println("INTRODUZCA EL VALOR DE B:");
        b = leer.nextDouble();
        System.out.println("INTRODUZCA EL VALOR DE C:");
        c = leer.nextDouble();
        disc = b*b-4*a*c;
        if(disc>0){
            x1 = ((-1)*b + Math.sqrt(disc))/(2*a);
            x2 = ((-1)*b - Math.sqrt(disc))/(2*a);
            System.out.println("LA RAIZ X1 ES:" +x1);
            System.out.println("LA RAIZ X2 ES:" +x2);

        }
        else {
            if(disc==0){
                System.out.println("LAS RAICES SON IGUALES"); 
                x1 = (-1*b)/(2*a);
                x2 = (-1*b)/(2*a);

            }
        }
        
    }
}