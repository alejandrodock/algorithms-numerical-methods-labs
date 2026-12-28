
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
public class seleccion {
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

    public void SELECCION_DIRECTA(int V[], int N, JTextArea CAJA) {
        int i, j, x = 1, menor = 1;
        for (i = 0; i < N - 1; i++) {
            menor = V[i];
            x = i;

            for (j = i; j < N; j++) {
                if (V[j] > menor) {
                    menor = V[j];
                    x = j;
                }

            }
            V[x] = V[i];
            V[i] = menor;
        }
        
            CAJA.append("\n SELECCION ES");
        

    }
    
    
}
