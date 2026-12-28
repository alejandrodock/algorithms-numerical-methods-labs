/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ej3y4iyl200;


import javax.swing.JOptionPane;
import javax.swing.JTextArea;


/**
 *
 * @author PC2
 */
public class ordenStrings {

    
    
    //PROCEDIMENTO DE GENERACION DE DATOS
    public void lectura(String V[], int N, JTextArea CAJA) {

        int i;
        
        for (i = 0; i <= N - 1; i++) {

          String dato = JOptionPane.showInputDialog("INTRODUZCA LOS NOMBRES");
          V[i]=dato;
    }
    }
    //MUESTRA LOS VECTORES 
     public void mostrar(String V[], int N, JTextArea CAJA) {
        int i;
        for (i = 0; i <= N - 1; i++) {
            CAJA.append("[" + V[i] + "]");
        }
    }
    
    
    //ORDENAMIENTO BURBUJA CON STRINGS -CARACTERES
   public void ordenaString(String V[], int N , JTextArea CAJA) {
       CAJA.append("\nVECTOR ORDENADO POR METODO DE LA BURBUJA");
       Burbuja(V,N);

   }
   
    //PROCEDIMIENTO DEL METODO BURBUJA
    public void Burbuja(String V[], int N){
        
        String aux;
        int np=N-1;
        
        for(int i=0;i<=N-1;i++){//BUCLE QE GENERA LAS VUELTAS NECESARIAS
            
            for(int j=0;j<=np-1;j++){//BUCLE QUE COMPARA TODOS LOS VALORES DEL VECTOR
                if(V[j].compareTo(V[j+1]) > 0){//comando que permite ordenar strings ALFABETICAMENTE
                aux = V[j];
                V[j]=V[j+1];
                V[j+1]=aux; 
 
                }
            }
            np = np-1;
        }

    }
    
    
    //METODO DE BUSQUEDA SECUENCIAL
    public void Secuencial(String V[],int N,String Busq , JTextArea CAJA){
        int i;
        for (i = 0; i <= N - 1; i++) {
            
            if(Busq.equals(V[i])){
               CAJA.append("\n"+V[i]+" Y APROBO LA UNIVERSIDAD"); 
            
            }

        }

    }

    void mostrar(String[] A, int N, String dato, JTextArea txtA_Muestra) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

  
}
