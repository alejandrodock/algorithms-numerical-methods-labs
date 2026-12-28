
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author dianex
 */
public class EJER_8 {
        public void lectura(int V[], int N) {
        int i;
        for (i = 0; i <= N - 1; i++) {

            String dato = JOptionPane.showInputDialog("INTRODUZCA LOS DATOS");//MENSAJE DE INTRODUCCION DE DATOS
            V[i] = Integer.parseInt(dato);
        }
    }
    
    //MUESTRA LOS VECTORES 
    public void mostrar(int V[], int N, JTextArea CAJA) {
        int i;
        for (i = 0; i <= N - 1; i++) {
            CAJA.append("[" + V[i] + "]");
        }
    }
    
    //GENERA VECTORES AL AZAR
    public void generar(int V[], int N) {
        Random alea = new Random();//COMANDO DE GENERACION ALEATORIA
        int i, k;
        for (i = 0; i <= N - 1; i++) {
            k = alea.nextInt(1000);
            V[i] = k;
        }
    }
    
    //PROCEDIMIENTO DEL METODO BURBUJA
    public void Burbuja(int V[], int N){
        
        int aux;
        int np=N-1;
        
        for(int i=0;i<=N-1;i++){//BUCLE QE GENERA LAS VUELTAS NECESARIAS
            
            for(int j=0;j<=np-1;j++){//BUCLE QUE COMPARA TODOS LOS VALORES DEL VECTOR
                if(V[j]>V[j+1]){
                aux = V[j];
                V[j]=V[j+1];
                V[j+1]=aux; 
 
                }
            }
            np = np-1;

        }

    }
    public void busquedaSecuencialOrdenado(int V[],int N,int e){
          int  sw=0,pos=0;
          int i=0;
          
          while(sw==0 && i<=(N-1)&& e>=V[i]){
              
              if(e==V[i]){
                  pos=i;
                  sw=1;
              }
              else{
                  i=i+1;
              }
              
          
          
          }
          if(sw==1){
              
           JOptionPane.showMessageDialog(null,"EL NUMERO DE TARJETAS DE IDENTIDAD SI SE ENCUENTRA EL NIÑO PUEDE SER VACUNADO");
          
          }
          else{
              
           JOptionPane.showMessageDialog(null,"EL NUMERO DE TARJETA "+V[i]+"NO EXISTE ");
          
          }
    }
}
