/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package practica1;

import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 *
 * @author Info. Industrial
 */
public class vector {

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

    public void sumar(int A[], int B[],int C[],  int N) {
        int i;
        for (i = 0; i <= N - 1; i++) {
            
            C[i] = A[i] + B[i];
            
       
        }
    }
    
    
     public void invertirVecto(int[] arreglo,int longitudDeArreglo) {
  
    int temporal; // VARIABLE AUXILIAR PARA ALMACENAR EN VALOR DE UNA POSICION
    
    // DIVIDIMOS EN DOS EL VECTOR
    for (int x = 0; x < longitudDeArreglo / 2; x++) {
     //ALMACENAMOS EN PRIMER DATO
      temporal = arreglo[x];
      // DEFINIMOS EN INDICE DE LA MITAD
      int indiceContrario = longitudDeArreglo - x - 1;
      // INTERCAMBIAMOS LOS VALORES
      arreglo[x] = arreglo[indiceContrario];
      arreglo[indiceContrario] = temporal;
    }
   
  
    
  }
    

}
