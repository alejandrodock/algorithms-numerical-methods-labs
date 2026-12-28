/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ordenamientovector;

import java.awt.TextArea;
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 *
 * @author Pc23
 */
public class Ordena {
    
   //PROCEDIMENTO DE GENERACION DE DATOS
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
    
    //metodo de obtencion sucesiva de menores
    public void MenorSucesivo(int V[], int N){
        int menor,posmenor = 0,SW,aux;
            for(int i=0;i<=N-2;i++){ //RECORRIDO Y BUSQUEDA DEL MENOR
                menor = V[i]; //DESCUBRIMOS EL ELEMENTO MENOR 
                posmenor=i; //INTERCAMBIAMOS CON EL QUE ESTA EN LA PRIMERA POSICION DE LA TABLA
                    for(int j=i+1;j<=N-1;j++){
                        if(V[j]<menor){
                            
                            menor = V[j];//AVERIGUAMOS EL MENOR DE LOS DEMAS ELEMENTOS
                            posmenor=j;//INTERCAMBIAMOS LAS POSICIONES
                            
                        }

                    }
                  V[posmenor]=V[i];
                        V[i]=menor;  

            }
    
    
    }
    
    
    public void sort(int A[], int ini,int fin){
        
        if(ini<fin){
            
         int mitad = (ini+fin)/2; //ENCUENTRA LA MITAD DEL VECTOR
        
        //USANDO RECURSIVIDAD LLAMAMOS AL MISMP0 PROCEDIMENTO
        sort(A,ini,mitad);
        sort(A,mitad+1,fin);
        
        merge(A, ini,mitad,fin);
        }
    
    }
    
    
    public void merge(int A[], int ini,int mitad,int fin){
        
        int n1 = mitad-ini+1;
        int n2 = fin - mitad;
        //*creAMOR VECTORES TEMPORALES
        int L[] = new int [n1];
        int R[] = new int [n2];
        
        //llevamos los datos a los arrays temporales
        for(int i=0;i<n1;i++){
            L[i]= A[ini+i];

          }
        
        for(int j=0;j<n2;j++){
            R[j]= A[mitad + j +1];

          }
        
        int i =0,j=0;
        int k= ini;
        
        while (i<n1 && j<n2){
            if(L[i]<= R[j]){
                A[k] = L[i];
                i++;
            }
            else{
                A[k]= R[j];
                j++;
                }
        k++;
        }
        
        while(i<n1){
            A[k]=L[i];
            i++;
            k++;
        }
        while(j<n2){
            A[k]=R[j];
            j++;
            k++;
        }
 
    }
    
    
    public void quicksort(int A[], int ini,int fin){
        int pivote = A[ini];
        int i = ini;
        int j=fin;
        int aux;
        
        
        while(i<j){
            while(A[i] <= pivote && (i<j))i++;
            while (A[i] > pivote)j--;
                if(i<j){
                    aux = A[i];
                    A[i]= A[j];
                    A[j] = aux;

            }
        
        }
        A[ini] = A[j];
        A[j] = pivote;
        if(ini < (j-1))
            quicksort(A,ini,j-1);
        if((j+1) < fin)
            quicksort(A,j+1,fin);
        
        
    
    }
    
            
    public void incersion(int A[],int N){
            int p ,j;
            int aux;
            
            for(p=1;p<N;p++){
            aux=A[p];
            j=p-1;
            while((j>=0) && (aux<A[j])){
                A[j+1]=A[j];
                j--;
                
            
            
            }
            A[j+1] = aux;
            
            }
    
    
    
    }        
    
    
    public void shell(int A[], int N){
        int m,sw,i,k,aux;
        m=N-1;
        sw=0;
        
        while(m!=1){
            sw=0;
            m=(m+1)/2;
            while(sw==0){
                sw=1;
                i=0;
                k=m;
                while(k<=N-1){
                    if(A[i]>A[k]){
                        aux=A[i];
                        A[i]= A[k];
                        A[k]=aux;
                        sw=0;

                    }
                i++;
                k++;
                
                
                }
            
            
            }
        
        }}
      
        //METODOS DE BUSQEDA DE ELEMENTOS
        
       public void busquedaSecuencial(int A[],int N,int e){
          int  sw=0,pos=0;
          int i=0;
          while(sw==0 && i<=N-1){
              
              if(e==A[i]){
                  pos=i;
                  sw=1;
              }
              else{
                  i=i+1;
              }
              
          
          
          }
          if(sw==1){
              
           JOptionPane.showMessageDialog(null,"EL ELEMENTO SI EXISTE EN LA POSICION "+pos);
          
          }
          else{
              
           JOptionPane.showMessageDialog(null,"EL ELEMENTO NO EXISTE ");
          
          }
    }
        
     
        public void busquedaSecuencialOrdenado(int A[],int N,int e){
          int  sw=0,pos=0;
          int i=0;
          
          while(sw==0 && i<=(N-1)&& e>=A[i]){
              
              if(e==A[i]){
                  pos=i;
                  sw=1;
              }
              else{
                  i=i+1;
              }
              
          
          
          }
          if(sw==1){
              
           JOptionPane.showMessageDialog(null,"EL EL NUMERO DE CARNET SE ENCUENTRA EN LA POSICION "+pos+"Y ELA EDAD CORRESPONDIENTE ES"+A[pos+1]);
          
          }
          else{
              
           JOptionPane.showMessageDialog(null,"EL ELEMENTO NO EXISTE ");
          
          }
    }
      
       public void binaria(String V[],int N, String e){
           int pos=0;
           int sw=0;
           int pi=0;
           int pf=N-1;
           int pm=(pi+pf)/2;
            while(sw==0 && pf>pi){
                if(e.compareTo(V[pm]) == 0){
                    sw=1;
                    pos=pm;

                    
                    
                    
                }
                else{
                    if(e.compareTo(V[pm]) > 0){
                    pi=pm; 
             
                    }
                    else{
                    pf=pm-1;
                    
                    }
                   
                }
                       
            pm=(pi+pf)/2;
            if(sw==1){
              
           JOptionPane.showMessageDialog(null,"EL ELEMENTO SI EXISTE EN LA POSICION "+pos);
          
          }
          else{
              
           JOptionPane.showMessageDialog(null,"EL ELEMENTO NO EXISTE ");
          
          }
           
            
            }
        
        }
      //PRACTICA 1 CARNET Y EDAD
       public void practica(int A[],int N){
           
       for (int i = 0; i <= N/2; i++) {

            String dato = JOptionPane.showInputDialog("INTRODUZCA EL NUMNERO DE CARNET");//MENSAJE DE INTRODUCCION DE DATOS
            A[i] = Integer.parseInt(dato);
            String dato1 = JOptionPane.showInputDialog("INTRODUZCA LA EDAD CORRESPONDIENTE");//MENSAJE DE INTRODUCCION DE DATOS
            A[i] = Integer.parseInt(dato1);
        }
       
            String dato = JOptionPane.showInputDialog("INTRODUZCA EL CARNET A BUSCAR");//MENSAJE DE INTRODUCCION DE DATOS
            int   e = Integer.parseInt(dato);

       }
       
       //GENERAR n NUMEROS PRIMOS EN JAVA
       
       
       public void n_primos(int A[],int n){
           
        int contador = 0;
        int numero = 2;

        while (contador < n) {
            if (esPrimo(numero)) {
                A[contador] = numero;
                contador++;
            }
            numero++;
        }
       
       }
       
        public static boolean esPrimo(int numero) {
            if (numero <= 1) {
                return false;
            }

            for (int i = 2; i <= Math.sqrt(numero); i++) {
                if (numero % i == 0) {
                    return false;
                }
            }

            return true;
        }
        
        public void CENTRALES(int A[],int n){
           int central;
           
           central = n/2;
           if (n % 2 == 0) {
            // pila de dimensión par
            int elementoCentral1 = A[central-1];
            int elementoCentral2 = A[central];
             JOptionPane.showMessageDialog(null,"Los elementos centrales son: " + elementoCentral1 + " y " + elementoCentral2);
          } else {
            // pila de dimensión impar
            int elementoCentral = A[central];
            JOptionPane.showMessageDialog(null,"El elemento central es: " + elementoCentral);
          }
        }
        
        
        
        
        
        
       
       }
        
    
     
    

