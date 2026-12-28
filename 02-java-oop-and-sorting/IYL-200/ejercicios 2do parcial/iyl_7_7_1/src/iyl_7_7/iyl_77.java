/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package iyl_7_7;

import java.util.Arrays;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 *
 * @author FAMILIA VEDIA MALLCU
 */
public class iyl_77 {

    public void lectura(String A[], int N) {

        int i;

        for (i = 0; i <= N - 1; i++) {

            String dato = JOptionPane.showInputDialog("INTRODUZCA LOS NOMBRES");
            A[i] = dato;
        }
    }

    public void mostrar(String A[], int N, JTextArea CAJA) {
        int i;
        for (i = 0; i <= N - 1; i++) {
            CAJA.append("[" + A[i] + "]");
        }
    }
    
    public void BusqBin(String A[], int N,String e, JTextArea CAJA) {
        
    int result = Arrays.binarySearch(A,e);
      CAJA.append("LA POSISION DEL ELEMENTO BUSCADO ES"+ result);
     
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
/*
    public void Busqueda_binario(String A[], int N, String e) {
        int sw = 0, pm;
        int pos = 0;
        int pi = 0;
        int pf = N - 1;
        pm = (pi + pf) / 2;
        while (sw == 0 && pf >= pi) {
            if (e.compareTo(A[pm])==0) {
                sw = 1;
                pos = pm;
            } else {
                if (e .compareTo(A[pm])>0) {
                    pi = pm + 1;
                } else {
                    pf = pm - 1;
                }
            }
            pm = (pi + pf) / 2;
        }
        if (sw == 1) {
            JOptionPane.showMessageDialog(null, "existe en la posicion" + pos);
        } else {
            JOptionPane.showMessageDialog(null, "no existe");
        }

    }
*/
}
