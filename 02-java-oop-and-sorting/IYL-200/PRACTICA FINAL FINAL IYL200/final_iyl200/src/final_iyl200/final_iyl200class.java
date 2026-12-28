/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package final_iyl200;



import java.util.Random;
import javax.swing.JOptionPane;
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

    
    
    
     public void genera_vector(int A[],  int m) { //CLASE QUE MUESTRA LA MATRIZ ORDENADAMENTE
        int i, j;
    
           for (int x=0;x<m;x++)
                A[x] = (int) (Math.random()*20)+1;
           
            
            
            
        }
    
    
    public void mostrar_vector(int A[],  int m, JTextArea jTextArea1) { //CLASE QUE MUESTRA LA MATRIZ ORDENADAMENTE
        int i, j;
    
            for (j = 0; j <= m - 1; j++) {
                jTextArea1.append("[" + A[j] + "]");
            }
            jTextArea1.append("\n");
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
    
    
  //PRIMER EJERCICIO PRACTICA 1
    public void ej1_1(int A[][],int m ,int n){
        int i,j,k,l,f=m-1,c=0,cont=1,aux1=1,aux2=m/2,aux3;
        
        for(i=0;i<aux2;i++){
            for(j=n-1;j>=i;j--){
                A[i][j] = cont;
                cont+=2;
            
            }
       

            for(k=aux1;k<(m-i);k++){
                        A[k][c] = cont;
                        cont+=2;

                    }
            aux1=aux1+1;
            c=c+1;
            for(l=c;l<n;l++){
                    A[f][l] = cont;
                    cont+=2;

                }
            f=f-1;
        }
        
        if(m%2==0){
        }
        else{
            cont+=2;
            for(aux3=n/2; aux3<n; aux3++){
                
                    A[((m)/2)][aux3]= cont;
                    cont-=2;
            }
        }
        
        
    }
    
    //SEGUNDO EJERCICIO PRACTICA 2
    
    public void ej2_1 (int A[][],int n,JTextArea jTextArea1){
        int i,j,k,cont=((n+1)/2),aux1=0,aux2=n-1,aux3=1;
        if (n<=3){
        JOptionPane.showMessageDialog(null,"la matriz es muy pequeña para esta funcion");
    }else{
         if (n%2==0){
            JOptionPane.showMessageDialog(null,"matrizes pares no admitadas"); 
            }else{
                  for (k=0;k<n;k++){
                    for (j=aux2;j>=aux1;j--){
                        A[k][j]=cont;                       
                    }
                    aux1+=1;                  
                    for (i=aux3;i<=aux2;i++){
                        A[i][k]=cont;                        
                    }              
                    for (j=aux3;j<=aux2;j++){
                        A[aux2][j]=cont;                        
                    }               
                    for(i=aux2-1;i>=aux3;i--){
                        A[i][aux2]=cont;                    
                    }
                    aux3+=1; 
                    aux2-=1;
                    cont-=1;
                }                                        
             }
        }
    }
    
    //EJERCICIO 3 PRACTICA 1
    
     public void invertirVector(int[] arreglo, int n) {
    int temporal; // El elemento temporal del arreglo que vamos a intercambiar
   
    // Nota: al dividir entre 2, si es flotante, se pasa al entero anterior. P. ej.
    // 5 / 2 = 2
    for (int x = 0; x < n / 2; x++) {
      // Guardar el actual
      temporal = arreglo[x]; 
      int indCont = n-x-1;
      
      arreglo[x] = arreglo[indCont];
      // El índice de la otra mitad
      arreglo[indCont] = temporal;
 
    }
    // El arreglo ya está invertido internamente
    
    
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
   
    
    //PRIMER EJERCICIO PRACTICA 2
    public void ej1_2(int A[][] , int n ){
    
        int i,j;
        int c=1,f=0,g=n-1;
        int nv = (n+1)/2;//LA MITAD DE LA DIMENSION DE LA MATRIZ
        
        for(int k=0;k<nv ;k++){//PRIMER BUCLE QUE DECIDE CUANTAS VUELTAS DAR
            
            for(j=g ; j>=f; j--){//PRIMER BUCLE DE IZQUIERDA A DERECHA
                A[k][j]=c;
                c=c+1;//LLENADO DE VALORES EN LA MATRIZ
            }
            
            for(i = f+1; i<=g; i++){//BUCLE DE ARRIBA HACIA ABAJO
                A[i][k]=c;
                c=c+1;//LENADO DE DATOS
            }
            
            for(j=f+1; j<=g; j++){//RECORRIDO DE IZQUIERDA A DERECHA
                A[g][j]=c;
                c=c+1;
            }
            for(i=g-1 ; i>=f+1; i--){//RECORRIDO DE ABAJO HACIA ARRIBA
                A[i][g]=c;
                c=c+1;
            }
            
            f=f+1;//TRANSISCION ENTRE VUELTAS
            g=g-1;

        }
   
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    //EJECRCIO 2 PRACTICA 2
     public void ej2_2(int A[][] , int n){//EJERCICIO 2 PRACTICA 2
    
        int i,j;
        int c=1,f=0,g=n-1;
        int nv = (n+1)/2;//LA MITAD DE LA DIMENSION DE LA MATRIZ
        int ccp = (n+1)/2;//CONSTANTE PARA EL LLENADO DE DATOS

        for(int k=0;k<nv ;k++){//PRIMER BUCLE QUE DECIDE CUANTAS VUELTAS DAR
            
            for(j=g ; j>=f; j--){//PRIMER BUCLE DE IZQUIERDA A DERECHA
              
                
                A[k][j]=ccp;
               
            }
            for(i = f+1; i<=g; i++){//BUCLE DE ARRIBA HACIA ABAJO
                A[i][k]=ccp;
                
            }
            for(j=f+1; j<=g; j++){//RECORRIDO DE IZQUIERDA A DERECHA
                A[g][j]=ccp;
             
            }
            for(i=g-1 ; i>=f+1; i--){//RECORRIDO DE ABAJO HACIA ARRIBA
                A[i][g]=ccp;
              
            }
             ccp=ccp-1;//SE REDUCE EN UNO EL VALOR A INGRESAR 
            f=f+1;//TRANSISCION ENTRE VUELTAS
            g=g-1;

        }
   
    }
     
     
     //EJERCICIO 3 PRACTICA 2
     
     public void ej3_2(int A[][], int n) {
             int i, j;
             int c = 1, f = 0, g = n - 1;
             int nv = (n + 1) / 2;
             
             for (int k = 0; k < nv; k++) {
               for (j = n-1; j >= f; j--) {
                     A[k][j] = c;
                     c = c + 1;
                 }
                 for (i = f+1; i <= g; i++) {
                     A[i][k] = c;
                     c = c + 1;
                 }
               if(k==((n+1)/2)-1){
             }       
                 else{
                for (j = f + 1; j <= n-1; j++) {
                     A[g][j] = c;
                     c = c + 1;
                 }
             }
               f=f+1;
               g=g+1;
             }
              }
     
     //EJERCICIO 4 PRACTICA 2
     public void ej4_2(int M[][], int n){
         int i,j;
         int C=1,f=0, g=n-1;
         double mitad;
         mitad = (double)n/2;
         int x=0;
         for(i=0;i<n;i++){
            for(j=x;j<n-x;j++){

               M[j][i] = 4; 
            }
            
            if(i+1<mitad){
                   x++;    
            }
            else{
               if(i+1>mitad){
                   x--;
               }     
            }
        }
     
         for(i=0;i<n;i++){
             for(j=0;j<n;j++){
                 if(M[j][i]==0){
                 
                 M[j][i] = 1;
                 }
             
             
             }
         
         }
         
     
     }
     
     
     
     
     
     
     
     
     //EJRCICIO 5 PRACTICA 2
    public void ej5_2(int A[][] , int n, int m ){//EJERCICIO 5 PRACTICA 2
    
        int i,j;
        int c=1;
        
        
        for( i=0; i<n ;i++){//BUCLE DEL RECORRIDO DE LA FILAS
            
             for(j=0; j<m; j++){//BUCLE DEL RECORRIDO DE LA COLUMNAS
                 
                 if(i<=j){//CONDICION DE LA MATRIZ TRIANGULAR SUPERIOR
                A[i][j]=c;
                c=c+1;
                 }
               else{
                A[i][j]=0;
               
                 }     
            }
        }
    }

   
    
    
    //EJERCICIO 6 PRACTICA 2
    
    public void ej6_2(int A[][] , int n, int m ){
    
        int i,j;
        int c=1;
        
        
        for( i=0; i<n ;i++){//BUCLE DE RECORRIDO DE LAS FILAS
            
             for(j=0; j<m; j++){//BUCLE DEL RECORRIDO DE LAS COLUMNAS
                 
                 if(i>=j){//CONDICION DE LA MATRIZ TRIANGULAR INFERIOR
                A[i][j]=c;
                c=c+1;
                 }
               else{
                A[i][j]=0;
               
                 } 
             }
        }
    }
//EJERCICIO 7 PRACTICA 2

    public void ej7_2(int A[][], int n){
        int i,j,aux1=0,aux2=n-1;
        int c = n*n; 
        int nv = (n+1)/2;
            for(int k =0;k<n-1;k++){
                for(i=aux1; i<=aux2;i++){
                    A[i][k] = c;
                    c-=1;
                }
            
             aux1+=1;   

                for(j=aux1; j<=aux2;j++){
                    A[aux2][j] = c;
                    c-=1;
                }

                for(i=aux2-1; i>=aux1-1;i--){
                    A[i][aux2] = c;
                    c-=1;
                }
                aux2-=1;
                for(j=aux2; j>=aux1;j--){
                    A[k][j] = c;
                    c-=1;
                }

            }
                

    }        
    
    
 //EJERCICIO 7 PRACTICA 2   
    public void ej77_2(int A[][], int n) {
        int i, j,aux1=0,aux2=n-1;
        int c = n*n;
        int nv = (n + 1) / 2;
        for (int k = 0; k < n-1; k++) {
           for (i=aux1;i<=aux2;i++){
                A[i][k]=c;
                c-=1;
            }
            aux1+=1;           
            for(j=(aux1);j<=aux2;j++){
                A[aux2][j]=c;
                c-=1;
            }         
            for(i=aux2-1;i>=aux1-1;i--){
                A[i][aux2]=c;
                c-=1;
            }       
            aux2-=1;
            for(j=aux2;j>=aux1;j--){
                A[k][j]=c;
                c-=1;
            }
            
            
        }
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
//EJERCICIO 8 PRACTICA 2
    
    public void ej8_2(int A[][], int n,int m,JTextArea jTextArea1){// n filas y "m" columnas
            int a=0,b = 0,c=0;
            int VAUX1[] = new int [50];
            jTextArea1.append("\n MESES DEL AÑO ENERO- DICIEMBRE \n");   
        //BUCLE QUE GENERA LA MATRIZ ALEATORIA 
        for (int x=0; x < n; x++) {
            for (int y=0; y < m; y++) {
                 A[x][y] = (int) (Math.random()*20+1);
             }
        }
        mostrar_matriz(A, n, 12, jTextArea1);
        
        //TOTAL VENTA DE LA COMPANIA
        for (int x=0; x < n; x++) {
            for (int y=0; y < m; y++) {
                a= A[x][y];
                
                b =b+a;
           }
           }
        jTextArea1.append("\nEL TOTAL DE VENTAS DE LA COMPAÑIA ES: "+ b +"\n"); 
    
     
    //TOTAL VENTAS POR SUCURSAL SUMA DE FILAS HORIZONTALES
    for (int x=0; x <n; x++) {
        
        for (int y=0; y < m; y++) {
            a= A[x][y];
            c=c+a;
        
        }
        VAUX1[x] = c;
         c=0;
    }
    jTextArea1.append("\nEL TOTAL DE VENTAS POR CADA SUCURSAL ES:\n");
    
    for (int x=0; x <n; x++) {
        
            jTextArea1.append(" ["+ VAUX1[x] +"]\n");
        
    
    }
    
    int mayor = 0 ;
    for(int cont =0 ; cont<n ;cont++){
            if(VAUX1[cont] > mayor){
           mayor = VAUX1[cont];
            }
        
    }
    
    
    jTextArea1.append("\nEL MAYOR DE LAS VENTAS POR SUCURSAL  ES:\n" + mayor );
   
        
       //TOTAL VENTAS POR SUCURSAL SUMA DE FILAS HORIZONTALES
        int d=0,e=0;int VAUX2[]= new int [50];
        for (int y=0; y <m; y++) {
            for (int x=0; x <n; x++) {
                e = A[x][y];
                d=d+e;
            }
            VAUX2[y]= d;
            d=0;
        }
jTextArea1.append("\nEL TOTAL DE VENTAS POR CADA MES ES:\n");
       for (int y=0; y<m; y++){
       
        jTextArea1.append(" ["+ VAUX2[y] +"]");
       
       }
      
       
       int menor = 10000000 ;
       for(int cont =0 ; cont<m ;cont++){
           if(VAUX2[cont]<menor){
               menor = VAUX2[cont];
           }
       } jTextArea1.append("\n");
       
        jTextArea1.append("\nEL MENOR DE VENTAS DE TODOS LOS MESES ES:\n"+ menor);
     
    
    }
    
    
    
 //EJERCICIO 9 PRACTICA 2
     
     public void ej9_2(int A[][], int n,int m,JTextArea jTextArea1){// n filas y "m" columnas
             float a=0,b = 0,c=0;
             float VAUX1[] = new float [50];
             jTextArea1.append("\n[A][B][C][D][E][F]\n");   
         //BUCLE QUE GENERA LA MATRIZ ALEATORIA 
         for (int x=0; x < n; x++) {
             for (int y=0; y < m; y++) {
                  A[x][y] = (int) (Math.random()*9+1);
              }
         }
         mostrar_matriz(A, n, 6, jTextArea1);
         
         //PROMEDIO DE NOTAS DE CADA ESTUDIANTE
         for (int x=0; x < n; x++) {
             for (int y=0; y < m; y++) {
                 a= A[x][y];
                 
                 b =b+a;
                 
            }
              float prom = b/6;
              VAUX1[x] = prom;
             prom = 0;
             b=0;
             
            }
         
         jTextArea1.append("\nEL PROMEDIO DE NOTAS DE CADA ESTUDIANTE ES:\n");
          for (int x=0; x<n; x++){
          
           jTextArea1.append(" ["+ VAUX1[x] +"]\n");
          
          }
          
          //HALLAMOS EL NUMERO DE ESTUDIANTES aprobados mayor a 5.1a
          int ac = 0;
           for (int x=0; x<n; x++){
                if(VAUX1[x]>=5.1){
                        ac=ac+1;
                
                }
           
           }
       jTextArea1.append("\nLA CANTIDAD DE ESTUDIANTES APROBADOS ES\n"+ ac);
       float VAUX2[]= new float [50]; float w=0,t=0;
        //PROMEDIO DE NOTAS DE CADA MATERIA
        for (int y=0; y < m; y++) {
            for (int x=0; x < n; x++) {
                w= A[x][y];
                
                t =t+w;
                
           }
             float prom = t/n;
             VAUX2[y] = prom;
            prom = 0;
            t=0;
            
           }
       
   jTextArea1.append("\nEL PROMEDIO DE NOTAS DE CADA MATERIA ES:\n");
    for (int y=0; y<m; y++){
    
     jTextArea1.append(" ["+ VAUX2[y] +"]");
    
    }
    
          
          float VAUX3[]= new float [50];
           //CANTIDAD DE NOTAS DE CADA MATERIAi
           
           int acu2=0;
           for (int y=0; y < m; y++) {
               for (int x=0; x < n; x++) {
                   
                   if(A[x][y]>5){
                   
                  acu2=acu2+1;
                   }
              }
               
                VAUX3[y] =acu2;
               acu2 = 0;
               t=0;
               
              }
          
      jTextArea1.append("\nEL NUMERO DE ALUMNOS APROBADOS DE CADA MATERIA ES:\n");
       for (int y=0; y<m; y++){
       
        jTextArea1.append(" ["+ VAUX3[y] +"]");
       
       }
     
 
}
     
  //EJERCICIO 10 PRACTICA 2   
     public void asignar_empleados(int A[][],int V[],int m,JTextArea jTextArea1){
        int i,j,sw=0,hn=0,he=0,aux1=100;
        Random alea=new Random();        
        sw=0;
        for(i=0;i<m;i++){
            for (j=0;j<7;j++){
                if (sw==1){
                  A[i][j]=1;  
                }else{
                  A[i][j]=alea.nextInt(12);  
                }                
            }
        }       
        mostrar_matriz(A,m,7,jTextArea1);
         //codigos de empleado
        for(i=0;i<m;i++){
            V[i]=aux1;
            aux1+=50; 
        }
        //mostrar codigos 
        for(i=0;i<m;i++){
          jTextArea1.append("\n codigo de empleado del trabajador Nro "+(i+1)+": "+V[i]);  
        }
    }
    public void hn_trabajadas(int A[][],int V[],int m,JTextArea jTextArea1,int aux1){
        int i,j,sw=0,aux2=-1,aux3=0,hn=0,he=0;
        Random alea=new Random();
        //busceda del codigo
        for(i=0;i<m;i++){
            if(V[i]==aux1){
                aux2=i;
            }
        }
        if(aux2==-1){
            jTextArea1.append("\n codigo de empleado no encontrado!");
        }else{
           // cantidad de hn trabajadas
        for(i=aux2;i==aux2;i++){
            for(j=0;j<7;j++){
                if (A[aux2][j]<=8){
                   hn=hn+A[i][j];
               }else{
                   hn+=8;
                   he=he+A[i][j]-8;
               }
            }
             
        }
        jTextArea1.append("\n Horas normales trabajadas del trabajador Nro "+(aux2+1)+" en la semana es: "+hn); 
        }
    }
    public void he_trabajadas(int A[][],int V[],int m,JTextArea jTextArea1,int aux1){
        int i,j,sw=0,aux2=-1,aux3=0,hn=0,he=0;
        Random alea=new Random();
        //busceda del codigo
        for(i=0;i<m;i++){
            if(V[i]==aux1){
                aux2=i;
            }
        }
        // cantidad de hn trabajadas
        if(aux2==-1){
            jTextArea1.append("\n codigo de empleado no encontrado!");
        }else{
           // cantidad de hn trabajadas
        for(i=aux2;i==aux2;i++){
            for(j=0;j<7;j++){
                if (A[aux2][j]<=8){
                   hn=hn+A[i][j];
               }else{
                   hn+=8;
                   he=he+A[i][j]-8;
               }
            }            
        }
        jTextArea1.append("\n Horas extras trabajadas del trabajador Nro "+(aux2+1)+" en la semana es: "+he);
        }         
    }
    public void total_hn(int A[][],int V[],int m,JTextArea jTextArea1,int aux1){
        int i,j,sw=0,aux2=-1,aux3=0,hn=0,he=0;
        Random alea=new Random();
        //busceda del codigo
        for(i=0;i<m;i++){
            if(V[i]==aux1){
                aux2=i;
            }
        }
        // cantidad de hn trabajadas
        if(aux2==-1){
            jTextArea1.append("\n codigo de empleado no encontrado!");
        }else{
           // cantidad de hn trabajadas
        for(i=aux2;i==aux2;i++){
            for(j=0;j<7;j++){
                if (A[aux2][j]<=8){
                   hn=hn+A[i][j];
               }else{
                   hn+=8;
                   he=he+A[i][j]-8;
               }
            }            
        }
        jTextArea1.append("\n Total de pago por horas normales del trabajador Nro "+(aux2+1)+"es: "+(hn*25));
        }
    }
    public void total_he(int A[][],int V[],int m,JTextArea jTextArea1,int aux1){
        int i,j,sw=0,aux2=-1,aux3=0,hn=0,he=0;
        Random alea=new Random();
        //busceda del codigo
        for(i=0;i<m;i++){
            if(V[i]==aux1){
                aux2=i;
            }
        }
        // cantidad de hn trabajadas
        if(aux2==-1){
            jTextArea1.append("\n codigo de empleado no encontrado!");
        }else{
           // cantidad de hn trabajadas
        for(i=aux2;i==aux2;i++){
            for(j=0;j<7;j++){
                if (A[aux2][j]<=8){
                   hn=hn+A[i][j];
               }else{
                   hn+=8;
                   he=he+A[i][j]-8;
               }
            }            
        }
        jTextArea1.append("\n Total de pago por horas normales del trabajador Nro "+(aux2+1)+"es: "+(he*35));
        }
    }
    public void total_hne(int A[][],int V[],int m,JTextArea jTextArea1,int aux1){
        int i,j,sw=0,aux2=-1,aux3=0,hn=0,he=0;
        Random alea=new Random();
        //busceda del codigo
        for(i=0;i<m;i++){
            if(V[i]==aux1){
                aux2=i;
            }
        }
        // cantidad de hn trabajadas
        if(aux2==-1){
            jTextArea1.append("\n codigo de empleado no encontrado!");
        }else{
           // cantidad de hn trabajadas
        for(i=aux2;i==aux2;i++){
            for(j=0;j<7;j++){
                if (A[aux2][j]<=8){
                   hn=hn+A[i][j];
               }else{
                   hn+=8;
                   he=he+A[i][j]-8;
               }
            }            
        }
        jTextArea1.append("\n Total de pago del trabajador Nro "+(aux2+1)+"es: "+((he*35)+(hn*25)));
        }
    }
     
     
     
     
     
     
    
}


     















    
    
    


