/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas;

/**
 *
 * @author Ivan Alejandro Mendoza Mendoza
 */
import javax.swing.JOptionPane;

public class Pilas_Class {
    
    
    public int MAX;
    public int tope;
    public int P[];
    public Pilas_Class (int n){
    
        MAX=n;
        P= new int[MAX];
        tope=0;
    }
    public boolean vacio(){
        if(tope==0){
            return true;
        }else{
            return false;
        }
    }
    public boolean lleno(){
        if(tope==MAX){
            return true ;
        }
        else{
            return false;
        }
    }
    public void adiciona (int e){
        if(!lleno()){
           P[tope]=e;
           tope=tope+1;
        }else{
            JOptionPane.showMessageDialog(null,"PILA LLENA");
        }
    }
    public int elimina (){
        int e=-9;
        if(!vacio()){
            tope=tope-1;
            e=P[tope];
        }else{
            JOptionPane.showMessageDialog(null,"PILA VACIA");
        }
        return e;
    }
    
    public void restaura (Pilas PA){
        int e;
        while(!PA.vacio()){
            e=PA.elimina();
            adiciona(e);
        }
    }
 
  public String listar (){
      String s="";
       Pilas_Class PA= new Pilas_Class (MAX);
      int e;
      while(!vacio()){
          e = elimina();
         PA.adiciona(e);
          s=s+""+e;
      
      }
      restaura (PA);
      return (s);
  }   
 
 public int suma (){
      int s=0;
      int e;
      Pilas PA = new Pilas(MAX);
      while(!vacio()){
          e=elimina();
          PA .adiciona(e);
          if(e%2==0){
              s=s+e;
          } }
          restaura(PA);
         
     
   return(s);
  }
  
      
    
    
    
    
}

