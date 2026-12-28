/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.final_iyl200;

import javax.swing.JTextArea;

/**
 *
 * @author Lenovo
 */
public class final_iyl200class {
    
    
    public void mostrar_matriz(int A[][], int n, int m, JTextArea jTextArea1) { //CLASE QUE MUESTRA LA MATRIZ ORDENADAMENTE
        int i, j;
        for (i = 0; i <= n - 1; i++) {
            for (j = 0; j <= m - 1; j++) {
                jTextArea1.append("[" + A[i][j] + "]");
            }
            jTextArea1.append("\n");
        }
    }

    public void genera_l(int A[][], int n) { //MATRIZ DE  TIPO L
        int c = 1, l = n - 1, v = 0;
        int i, j;
        for (int k = 0; k < n; k++) {
            for (i = 0; i < l; i++) {
                A[i][k] = c;
                c = c + 1;
            }
            for (j = v; j < n; j++) {
                A[l][j] = c;
                c = c + 1;
            }
            l = l - 1;
            v = v + 1;
        }
    }

    public void genera_U(int A[][], int n) {   //MATRIZ DE TIPO U
        int i, j;
        int c = 1, f = 0, g = n - 1;
        int nv = (n + 1) / 2;
        for (int k = 0; k < nv; k++) {
            for (i = 0; i <= g; i++) {
                A[i][k] = c;
                c = c + 1;
            }
            for (j = f + 1; j <= g; j++) {
                A[g][j] = c;
                c = c + 1;
            }
            for (i = g - 1; i >= 0; i--) {
                A[i][g] = c;
                c = c + 1;
            }
            f = f + 1;
            g = g - 1;
        }
    }

    public void genera_caracol(int A[][], int n) {  //MATRIZ TIPO CARACOL DE IZQUIERDA A DERECHA
        int i, j;
        int c = 1, f = 0, g = n - 1;
        int nv = (n + 1) / 2;
        for (int k = 0; k < nv; k++) {
            for (i = f; i <= g; i++) {
                A[i][k] = c;
                c = c + 1;
            }
            for (j = f + 1; j <= g; j++) {
                A[g][j] = c;
                c = c + 1;
            }
            for (i = g - 1; i >= f; i--) {
                A[i][g] = c;
                c = c + 1;
            }
            for (j = g - 1; j >= f + 1; j--) {
                A[k][j] = c;
                c = c + 1;
            }
            f = f + 1;
            g = g - 1;
        }
    }

    public void generaReloj(int A[][], int n) { //MATRIZ EN FORMA DE RELOJ
        int i, j;
        int c = 1, f = 0, g = n - 1;
        int nv = (n + 1) / 2;
        for (int k = 0; k < nv; k++) {
            for (j = f; j <= g; j++) {
                A[k][j] = c;
                c = c + 1;
            }
            f = f + 1;
            g = g - 1;
        }
        if (n % 2 == 0) {
            f = nv - 1;
        } else {
            f = nv - 2;
        }
        g = nv;
        for (int k = nv - 1; k < n; k++) {
            for (j = g; j <= f; j++) {
                A[k][j] = c;
                c = c + 1;
            }
            g = g - 1;
            f = f + 1;
        }
    }
   
    
    
    
    
    
    
    
    
    
    
    
}
