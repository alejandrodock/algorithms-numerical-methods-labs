/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package proyect5;

import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class Proyect5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         int V[]=new int [100];
       int i=1,x,k,p,cont=0,menor,j,z;
       Scanner leer=new Scanner(System.in);
       System.out.print("Introduxca un numero: ");
       x=leer.nextInt();
       z=x;
       while(x>0){
           p=x%10;
           x=x/10;
           cont=cont+1;
       }
       while(z>0){
           V[i]=z%10;
           z=z/10;
           i=i+1;
       }
       System.out.print("vector= ");
       for(i=1;i<=cont;i++){
           System.out.print("["+V[i]+"],");
       }
       menor=V[1];
       for(i=1;i<=cont;i++){
           if(V[i]<menor){
               menor=V[i];
           }
       }
       System.out.print("Resultado: "+menor);
    }
    
}
