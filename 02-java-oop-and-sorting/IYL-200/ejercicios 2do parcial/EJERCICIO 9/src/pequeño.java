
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
 * @author MARY LUZ
 */
public class pequeño {
    public void lectura(int V[], int N) {
        int i;
        for (i = 0; i <= N - 1; i++) {

            String dato = JOptionPane.showInputDialog("dame dato");
            V[i] = Integer.parseInt(dato);
        }
    }

    public void mostrar(int V[], int N, JTextArea CAJA) {
        int i;
        for (i = 0; i <= N - 1; i++) {
            CAJA.append("[" + V[i] + "]");
        }
    }

    public void generar(int V[], int N) {
        Random alea = new Random();
        int i, k;
        for (i = 0; i <= N - 1; i++) {
            k = alea.nextInt(100);
            V[i] = k;
        }
    }
    public void SELECCIONDIRECTA(int V[], int N, JTextArea CAJA) {
        int i, j, x = 1, menor = 1;
        for (i = 0; i < N - 1; i++) {
            menor = V[i];
            x = i;

            for (j = i; j < N; j++) {
                if (V[j] < menor) {
                    menor = V[j];
                    x = j;
                }

            }
            V[x] = V[i];
            V[i] = menor;
        }
    }
    
   public void IVAN(int V[], int N, int Busq, JTextArea CAJA) { 
       int i;
      for (i = 0; i < N - 1; i++) {
          if(Busq==V[i]){
              CAJA.append("el"+ i +"esimo termino es :"+V[i] );
          }
      }
   }
}
public void PEQUEÑO(int V[],int N,JTextArea CAJA){
        int MENOR=0,i;
        for(i=0;i<N;i++){
            
           CAJA.append("[" + V[i] + "]");
            if(V[i]<MENOR){
                MENOR=V[i];
            }
        }
          CAJA.append("\n EL K-ESIMO esta en la pocicion");
    }
