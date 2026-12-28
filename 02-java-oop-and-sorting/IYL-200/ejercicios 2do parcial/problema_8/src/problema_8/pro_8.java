/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package problema_8;

import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 *
 * @author dianex
 */
public class pro_8 {

    public void mostrar(int V[], int N, int M[], int O, JTextArea CAJA) {
        int i;
        CAJA.append("los que perdieron en logica \n");
        for (i = 0; i <= N - 1; i++) {

            CAJA.append(" [" + V[i] + "]");

        }

        CAJA.append(" \n los que perdieron en INFORMATICA \n ");
        for (i = 0; i <= O - 1; i++) {

            CAJA.append(" [" + M[i] + "] ");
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

    public void lectura_8(int V[], int N, JTextArea CAJA, int M[], int O) {

        int i, k, j;
        for (i = 0; i <= N - 1; i++) {

            String dato = JOptionPane.showInputDialog("dame dato de logica");
            V[i] = Integer.parseInt(dato);
        }
        for (i = 0; i <= O - 1; i++) {
            String dato1 = JOptionPane.showInputDialog("dame dato de informatica");
            M[i] = Integer.parseInt(dato1);
        }

    }

    public void BURBUJA(int V[], int N, JTextArea CAJA) {
//        Random alea = new Random();
        int i, np = N - 1, aux, j;
        for (i = 0; i <= N - 1; i++) {
            for (j = 0; j <= np - 1; j++) {
                if (V[j] > V[j + 1]) {//J+1 POR QUE DEBE COMPARAR DESDE UNA POSICION  MAYOR
                    aux = V[j];
                    V[j] = V[j + 1];
                    V[j + 1] = aux;
                }

            }
            np = np - 1;
        }

    }

    public void binaria(int V[], int a, int e, int M[], int b) {
        int pos = 0;

        int sw = 0;
        int pi = 0;
        int pf = a - 1;
        int pm = (pi + pf) / 2;

        while (sw == 0 && pf >= pi) {
            if (e == V[pm]) {
                sw = 1;
                pos = pm;

            } else {
                if (e > V[pm]) {
                    pi = pm + 1;

                } else {
                    pf = pm - 1;

                }

            }

            pm = (pi + pf) / 2;
        }
        int pos1 = 0;

        int sw1 = 0;
        int pi1 = 0;
        int pf1 = b- 1;
        int pm1 = (pi1 + pf1) / 2;

        while (sw1 == 0 && pf1 >= pi1) {
            if (e == M[pm1]) {
                sw1 = 1;
                pos1 = pm1;

            } else {
                if (e > M[pm1]) {
                    pi1 = pm1 + 1;

                } else {
                    pf1 = pm1 - 1;

                }

            }

            pm1 = (pi1 + pf1) / 2;
        }
        if (sw == 1 && sw1 == 1) {

            JOptionPane.showMessageDialog(null, "EL ELEMENTO LOGICA E INFORMATICA");

        } else {
            if (sw == 1) {

                JOptionPane.showMessageDialog(null, "EL ELEMENTO LOGICA");

            } else {
                if (sw1 == 1) {

                    JOptionPane.showMessageDialog(null, "EL ELEMENTO INFORMATICA");

                }

            }
        }
    }
}
