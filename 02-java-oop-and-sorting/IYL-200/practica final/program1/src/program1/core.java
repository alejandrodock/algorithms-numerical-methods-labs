/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package program1;

import java.util.Random;
import javax.swing.*;
import javax.swing.JTextArea;

/**
 *
 * @author DELL
 */
public class core {
    public void mostrar_M(int A[][],int m,int n,JTextArea jTextArea1){
        int i,j;
        for (i=0;i<m;i++){
            for (j=0;j<n;j++){
                jTextArea1.append("["+A[i][j]+"]"); 
            }
            jTextArea1.append("\n"); 
        }
    }
    public void limpiar(int A[][],int n){
        int i,j;
        for (i=0;i<n;i++){
            for(j=0;j<n;j++){
               A[i][j]=0; 
            }
        }
    }
    public void genera1(int A[][],int n,JTextArea jTextArea1){
        int i,j,k,cont=1,aux1=0,aux2=n-1,aux3=1;
        if (n<=3){
        JOptionPane.showMessageDialog(null,"la matriz es muy pequeña para esta funcion");
    }else{
         if (n%2==0){
            JOptionPane.showMessageDialog(null,"matrizes pares no admitadas"); 
        }  else{
                for (k=0;k<n;k++){
                  for (j=aux2;j>=aux1;j--){
                    A[k][j]=cont;
                    cont+=1;
                  }
                  aux1+=1;                  
                  for (i=aux3;i<=aux2;i++){
                      A[i][k]=cont;
                      cont+=1;
                  }              
                  for (j=aux3;j<=aux2;j++){
                      A[aux2][j]=cont;
                      cont+=1;
                  }               
                  for(i=aux2-1;i>=aux3;i--){
                      A[i][aux2]=cont;
                      cont+=1;
                  }
                  aux3+=1; 
                  aux2-=1;
                }
            } 
        }               
    }
    public void genera2 (int A[][],int n,JTextArea jTextArea1){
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
    public void genera3 (int A[][],int n,JTextArea jTextArea1){
        int i,j,k,cont=1,aux1=0,aux2=n-1,aux3=1;
        if (n<=3){
            JOptionPane.showMessageDialog(null,"la matriz es muy pequeña para esta funcion");
        }else{
            for (k=0;k<((n+1)/2);k++){              
                for (j=n-1;j>=aux1;j--){
                    A[k][j]=cont;
                    cont+=1;
                  }
                  aux1+=1;          
                for (i=aux3;i<=aux2;i++){
                      A[i][k]=cont;
                      cont+=1;
                  }
                if (n%2==0){
                    for (j=aux3;j<n;j++){                      
                      A[aux2][j]=cont;
                      cont+=1;
                    } 
                }else{
                   if(k+1==((n+1)/2)){
                    
                   }else{
                    for (j=aux3;j<n;j++){                      
                      A[aux2][j]=cont;
                      cont+=1;
                    } 
                  }  
                }                                                   
                  aux3+=1; 
                  aux2-=1;
                }
        }
    } 
    public void genera4 (int A[][],int n,JTextArea jTextArea1){
        int i,j,k,aux1=0,aux2=n,aux3=(n/2),aux4=((n+1)/2);
        if (n<=3){
        JOptionPane.showMessageDialog(null,"la matriz es muy pequeña para esta funcion");
    }else{
         if (n%2==0){
            JOptionPane.showMessageDialog(null,"matrizes pares no admitadas"); 
        }  else{
             for(i=0;i<n;i++){
                 for(j=0;j<n;j++){
                     A[i][j]=1;
                 }
             }
             for(k=0;k<((n+1)/2);k++){
                 for (i=aux1;i<aux2;i++){
                     A[i][k]=4;
                 }                 
                 aux1+=1;
                 aux2-=1;                
             }
             for(k=(n/2);k<n;k++){                                  
                for(i=aux3;i<aux4;i++){
                   A[i][k]=4; 
                } 
                aux3-=1;
                aux4+=1;
             }
         }
    }
        
    }
    public void genera5 (int A[][],int n,JTextArea jTextArea1){
        int i,j,aux1=0,cont=1;
        for (i=0;i<n;i++){
            for(j=aux1;j<n;j++){
                A[i][j]= cont;
                cont+=1;
            }
            aux1+=1;
        }
    }
    public void imp_genera5_6 (int A[][],int m,int n,JTextArea jTextArea1){
        int i,j;
        for (i=0;i<m;i++){
            for (j=0;j<n;j++){
                 if (A[i][j]==0){
                     jTextArea1.append("[  ]");
                 } else{
                     jTextArea1.append("["+A[i][j]+"]");
                 }
            }
            jTextArea1.append("\n"); 
        }
    }
    public void genera6 (int A[][],int n,JTextArea jTextArea1){
        int i,j,aux1=0,cont=1;
        for (i=0;i<n;i++){
            for(j=0;j<=aux1;j++){
                A[i][j]=cont;
                cont+=1;
            }
            if (i==1){
                cont-=1;
            }
            aux1+=1;
        }
    }
    public void genera7 (int A[][],int n,JTextArea jTextArea1){
        int i,j,k,cont=n*n,aux1=0,aux2=n-1,aux3=1;
        if (n<=3){
        JOptionPane.showMessageDialog(null,"la matriz es muy pequeña para esta funcion");
    }else{
         if (n%2==0){
            JOptionPane.showMessageDialog(null,"matrizes pares no admitadas"); 
        }  else{
             for (k=0;k<n;k++){
                  for (i=aux1;i<=aux2;i++){
                      A[i][k]=cont;
                      cont-=1;
                  }
                  aux1+=1;                  
                  for(j=aux3;j<=aux2;j++){
                      A[aux2][j]=cont;
                      cont-=1;
                  }                               
                  for(i=aux2-1;i>=k;i--){
                      A[i][aux2]=cont;
                      cont-=1;
                  }                
                  for (j=aux2-1;j>=aux3;j--){
                      A[k][j]=cont;
                      cont-=1;
                  }
                  aux3+=1;
                  aux2-=1;
                }
         }
        }
    }
    public void compañia (int A[][],JTextArea jTextArea1){
        int i,j,sw=0,m,Tv=0,aux1=0,aux2=0;
        Random alea=new Random();
        String dato = JOptionPane.showInputDialog("Introduzca el numero de sucursales: ");
        m=Integer.parseInt(dato);
        int V[]=new int [m];
        int v[]=new int [12];
        //generar ventas aleatoriamente o asignar un numero fijo
        sw=0;
        for(i=0;i<m;i++){
            for (j=0;j<12;j++){
                if (sw==1){
                  A[i][j]=1;  
                }else{
                  A[i][j]=alea.nextInt(100);  
                }
                 
            }
        }       
        mostrar_M(A,m,12,jTextArea1);
        // ventas totales de la compañia;
        for (i=0;i<=m;i++){
            for (j=0;j<=12;j++){
                Tv=Tv+A[i][j];
            }
        }    
         jTextArea1.append("Las ventas Totales de la compañia es: "+Tv);
        //ventas anuales por sucursal;
        for (i=0;i<m;i++){
            for (j=0;j<12;j++){
                V[i]=V[i]+A[i][j];
            }
        }
        //imprimir las ventas de cada sucursal
        for(i=0;i<m;i++){
            jTextArea1.append("\n ventas totales del sucursal Nro "+(i+1)+" = "+V[i]);
        }
        // sucursal que vendio mas;
        jTextArea1.append("\n");
        aux1=V[0];
        /*for(i=0;i<m;i++){
            jTextArea1.append("["+V[i]+"],");
        }*/
        for (i=1;i<m;i++){
            if(aux1<V[i]){
                aux1=V[i];
                aux2=i;
            }
        }
        jTextArea1.append("\n La sucursal que vendio mas es: Nro "+(aux2+1)+" = "+aux1);
        // mes que menos vendio la compañia       
        for (i=0;i<12;i++){
            for (j=0;j<m;j++){
                v[i]=v[i]+A[j][i];
            }
        }
        jTextArea1.append("\n");
        for(i=0;i<12;i++){
            jTextArea1.append("["+v[i]+"],");
        }
        aux1=v[0];
        for(i=1;i<12;i++){
            if(aux1>v[i]){
                aux1=v[i];
                aux2=i;
            }
        }
        switch(aux2){
            case 0:
               jTextArea1.append("\n El mes que menos vendio la compañia es Enero "); 
               break;
            case 1:
               jTextArea1.append("\n El mes que menos vendio la compañia es Febrero ");
               break;
            case 2:
               jTextArea1.append("\n El mes que menos vendio la compañia es Marzo ");
               break;
            case 3:
               jTextArea1.append("\n El mes que menos vendio la compañia es Abril ");
               break;
            case 4:
               jTextArea1.append("\n El mes que menos vendio la compañia es Mayo ");
               break;
            case 5:
               jTextArea1.append("\n El mes que menos vendio la compañia es Junio ");
               break;
            case 6:
               jTextArea1.append("\n El mes que menos vendio la compañia es Julio ");
               break;
            case 7:
               jTextArea1.append("\n El mes que menos vendio la compañia es Agosto ");
               break;
            case 8:
               jTextArea1.append("\n El mes que menos vendio la compañia es Septiembre ");
               break;
            case 9:
               jTextArea1.append("\n El mes que menos vendio la compañia es Octubre ");
               break;
            case 10:
               jTextArea1.append("\n El mes que menos vendio la compañia es Noviembre ");
               break;
            case 11:
               jTextArea1.append("\n El mes que menos vendio la compañia es Diciembre ");
               break;
        }
        //jTextArea1.append("\n El mes que menos vendio la compañia es en: "+(aux2+1));
        
    }
    public void Total_ventas(int A[][],int m,JTextArea jTextArea1){
        int i,j,sw=0,Tv=0,aux1=0,aux2=0;  
        jTextArea1.append("\n");
        // ventas totales de la compañia;
        for (i=0;i<=m;i++){
            for (j=0;j<=12;j++){
                Tv=Tv+A[i][j];
            }
        }    
         jTextArea1.append("Las ventas Totales de la compañia es: "+Tv);
    }
    public void total_por_sucursal(int A[][],int m,JTextArea jTextArea1){
        int i,j;
        jTextArea1.append("\n");
        int V[]= new int[m];
        for (i=0;i<m;i++){
            for (j=0;j<12;j++){
                V[i]=V[i]+A[i][j];
            }
        }
        for(i=0;i<m;i++){
            jTextArea1.append("\n ventas totales del sucursal Nro "+(i+1)+" = "+V[i]);
        }
    }
    public void sucursal_mas_valiosa(int A[][],int m,JTextArea jTextArea1){
        int i,j,sw=0,Tv=0,aux1=0,aux2=0;
        jTextArea1.append("\n");
        int V[]=new int [m];
        for (i=0;i<m;i++){
            for (j=0;j<12;j++){
                V[i]=V[i]+A[i][j];
            }
        }
        aux1=V[0];
        /*for(i=0;i<m;i++){
            jTextArea1.append("["+V[i]+"],");
        }*/
        for (i=1;i<m;i++){
            if(aux1<V[i]){
                aux1=V[i];
                aux2=i;
            }
        }
        jTextArea1.append("\n La sucursal que vendio mas es: Nro "+(aux2+1)+" = "+aux1);
    }
    public void mes_que_menos_vendio(int A[][],int m,JTextArea jTextArea1){
        int i,j,aux1=0,aux2=0;
        int v[]=new int [12];
        for (i=0;i<12;i++){
            for (j=0;j<m;j++){
                v[i]=v[i]+A[j][i];
            }
        }
        jTextArea1.append("\n");
        for(i=0;i<12;i++){
            jTextArea1.append("["+v[i]+"],");
        }
        aux1=v[0];
        for(i=1;i<12;i++){
            if(aux1>v[i]){
                aux1=v[i];
                aux2=i;
            }
        }
        switch(aux2){
            case 0:
               jTextArea1.append("\n El mes que menos vendio la compañia es Enero "); 
               break;
            case 1:
               jTextArea1.append("\n El mes que menos vendio la compañia es Febrero ");
               break;
            case 2:
               jTextArea1.append("\n El mes que menos vendio la compañia es Marzo ");
               break;
            case 3:
               jTextArea1.append("\n El mes que menos vendio la compañia es Abril ");
               break;
            case 4:
               jTextArea1.append("\n El mes que menos vendio la compañia es Mayo ");
               break;
            case 5:
               jTextArea1.append("\n El mes que menos vendio la compañia es Junio ");
               break;
            case 6:
               jTextArea1.append("\n El mes que menos vendio la compañia es Julio ");
               break;
            case 7:
               jTextArea1.append("\n El mes que menos vendio la compañia es Agosto ");
               break;
            case 8:
               jTextArea1.append("\n El mes que menos vendio la compañia es Septiembre ");
               break;
            case 9:
               jTextArea1.append("\n El mes que menos vendio la compañia es Octubre ");
               break;
            case 10:
               jTextArea1.append("\n El mes que menos vendio la compañia es Noviembre ");
               break;
            case 11:
               jTextArea1.append("\n El mes que menos vendio la compañia es Diciembre ");
               break;
        }
    }
    public void imp_matriz_empresa (int A[][],int m,int n,JTextArea jTextArea1){
        int i,j;
        for (i=0;i<m;i++){
            for (j=0;j<n;j++){
                jTextArea1.append("["+A[i][j]+"]"); 
            }
            jTextArea1.append("\n"); 
        }
    }
    public void calificafiones (int A[][],JTextArea jTextArea1){
        int i,j,sw=0,m,apro=0,aux1=0,aux2=0;
        Random alea=new Random();
        String dato = JOptionPane.showInputDialog("Introduzca el numero de estudiantes: ");
        m=Integer.parseInt(dato);
        int V[]=new int [m];
        sw=0;
        for(i=0;i<m;i++){
            for (j=0;j<6;j++){
                if (sw==1){
                  A[i][j]=1;  
                }else{
                  A[i][j]=alea.nextInt(100);  
                }                
            }
        }       
        mostrar_M(A,m,6,jTextArea1);
        //promedio de cada estudiante
        for (i=0;i<m;i++){
            for (j=0;j<6;j++){
                V[i]=V[i]+A[i][j];
            }
        }
        for(i=0;i<m;i++){
            jTextArea1.append("\n El promedio del estudiante Nro "+(i+1)+" = "+(V[i]/6));
        }
        //numero de estudiantes que aprovaron cada materia
        for(j=0;j<6;j++){
          for(i=0;i<m;i++){
            if(A[i][j]>=61){
                apro+=1;               
            }
          } 
          jTextArea1.append("\n En la materia "+(j+1)+" aprovaron: "+apro);
          apro=0;
        }
        // numero de estudiantes que reprovaron cada materia
        for(j=0;j<6;j++){
          for(i=0;i<m;i++){
            if(A[i][j]<61){
                apro+=1;               
            }
          } 
          jTextArea1.append("\n En la materia "+(j+1)+" reprovaron: "+apro);
          apro=0;
        }
        //promedio de cada materia
        for(j=0;j<6;j++){
            for(i=0;i<m;i++){
                aux1=aux1+A[i][j];
            }
            jTextArea1.append("\n El promedio de la materia "+(j+1)+" es: "+(aux1/m));
            aux1=0;
        }
    }
    public void nota_promedio(int A[][],int m,JTextArea jTextArea1){
        int i,j,sw=0,apro=0,aux1=0,aux2=0;
        int V[]=new int [m];
        jTextArea1.append("\n");
        for (i=0;i<m;i++){
            for (j=0;j<6;j++){
                V[i]=V[i]+A[i][j];
            }
        }
        for(i=0;i<m;i++){
            jTextArea1.append("\n El promedio del estudiante Nro "+(i+1)+" = "+(V[i]/6));
        }
    }
    public void numero_de_aprovados_por_materia(int A[][],int m,JTextArea jTextArea1){
        int i,j,apro=0;
        jTextArea1.append("\n");
        for(j=0;j<6;j++){
          for(i=0;i<m;i++){
            if(A[i][j]>=61){
                apro+=1;               
            }
          } 
          jTextArea1.append("\n En la materia "+(j+1)+" aprovaron: "+apro);
          apro=0;
        }
    }
    public void numero_de_reprovados_por_materia(int A[][],int m,JTextArea jTextArea1){
        int i,j,apro=0;
        jTextArea1.append("\n");
        for(j=0;j<6;j++){
          for(i=0;i<m;i++){
            if(A[i][j]<61){
                apro+=1;               
            }
          } 
          jTextArea1.append("\n En la materia "+(j+1)+" reprovaron: "+apro);
          apro=0;
        }
    }
    public void nota_promedio_por_materia(int A[][],int m,JTextArea jTextArea1){
        int i,j,aux1=0;
        jTextArea1.append("\n");
        for(j=0;j<6;j++){
            for(i=0;i<m;i++){
                aux1=aux1+A[i][j];
            }
            jTextArea1.append("\n El promedio de la materia "+(j+1)+" es: "+(aux1/m));
            aux1=0;
        }
    }
    public void sueldo (int A[][],int n,JTextArea jTextArea1){
        int i,j,sw=0,m,hn=0,he=0,aux1=100;
        Random alea=new Random();
        String dato = JOptionPane.showInputDialog("Introduzca el numero de trbajadores: ");
        m=Integer.parseInt(dato);
        int V[]=new int [m];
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
        mostrar_M(A,m,7,jTextArea1);
        //codigos de empleado
        for(i=0;i<m;i++){
            V[i]=alea.nextInt(1-aux1);
            aux1+=50; 
        }
        //mostrar codigos 
        for(i=0;i<m;i++){
          jTextArea1.append("\n codigo de empleado del trabajador Nro "+(i+1)+": "+V[i]);  
        }
        //cantidad de horas trabajadas con codigo de empleado
        
        /*for (i=0;i==m;i++){
            for(j=0;j<7;j++){
               if (A[i][j]<=8){
                   hn=hn+A[i][j];
               }else{
                   hn+=8;
                   he=A[i][j]-8;
               }
            }
          jTextArea1.append("\n Horas normales trabajadas del traba en la semana es: "+hn);  
          jTextArea1.append("\n La canidad de horas extras trabajadas en la semana es: "+he);
          //total de pago por horas
          jTextArea1.append("\n Total de pago por horas normales es: "+(hn*25));
          jTextArea1.append("\n Total de pago por horas extras es: "+(he*35));
          //total a pagar
          jTextArea1.append("\n Total de pago por horas extras es: "+(he*35));
        }*/
    }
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
        mostrar_M(A,m,7,jTextArea1);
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
