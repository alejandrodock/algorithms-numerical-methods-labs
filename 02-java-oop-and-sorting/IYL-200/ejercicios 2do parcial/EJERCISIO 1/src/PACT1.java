/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 *
 * @author dianex
 */

public class PACT1 {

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
            CAJA.append(" [" + V[i] + "] ");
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

    public void BUSQUEDA1(int V[], int N, int p, JTextArea CAJA) {
        int i, cont = 0;
        for (i = 0; i <= N - 1; i++) {
            if (V[i] == p) {
                cont = cont + 1;

            }

        }
        CAJA.append("\n El numero existe y se repite " + cont + " veces\n");
    }
         } 
             
         
    
    
    
    
    
    
    
    
    
    
    
    
   
    
