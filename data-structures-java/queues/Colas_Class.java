/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colas;

import javax.swing.JOptionPane;

/**
 *
 * @author Ivan Alejandro Mendoza Mendoza
 */
public class Colas_Class {
    public int MAX, C[],inicio,fin,aux;
    
    public Colas_Class(int n){
        MAX =n;
        C = new int[MAX];
        fin=0; inicio=0;

    }
    
    public boolean vacio(){
    if(inicio==fin){
        return true;
    }
    else{
        return false;
    }
    }
    
    public boolean lleno(){
    if(fin==MAX){
        return true;
    }
    else{
        return false;
    }
    }
    
    public void Adiciona(int e){
        if(!lleno()){
            C[fin]=e;
            fin=fin+1;
        }
        else{
            JOptionPane.showMessageDialog(null,"Cola Llena");
        }
    }
    
    public int  Elimina(){
        int e=-1;
        if(!vacio()){
            e=C[inicio];
            inicio=inicio+1;
        }
        else{
            JOptionPane.showMessageDialog(null,"Cola Vacia");
        }
        return e;
    }
    
    public void Restaura(Colas_Class CA){
        int e;
        inicio=fin=aux;
        while(!vacio()){
            e=CA.Elimina();
            Adiciona(e);
        }
       
    }
    
    public String Listar(){
        String s = "";
        int e;
        Colas_Class CA= new Colas_Class(MAX);
        aux=inicio;
        while(!vacio()){
            e=Elimina();
            
            s =s + " " +e;
            CA.Adiciona(e);
        }
       Restaura(CA);
       return (s);
    }
    
    public int BuscaMenor() {
        int e, m;
        aux = fin;
        m = Elimina();
        Adiciona(m);
        while (inicio != aux) {
            e = Elimina();
            Adiciona(e);
            if (e < m) {
                m = e;
            }
        }
        return (m);
    }
    
    public void EliminaX(int x) {
        int e;
        boolean sw = true;
        aux = fin;
        while (inicio != aux) {
            e = Elimina();
            if (e != x && sw == true) {
                Adiciona(e);
            } else {
                if (sw == true) {
                    sw = false;
                } else {
                    Adiciona(e);
                }
            }
        }
    }
    
    //COPIAR UNA COLA A OTRA 
    Colas_Class Copia(Colas_Class col){
        int e;
        Colas_Class col1 = new Colas_Class(MAX);
        Colas_Class col2 = new Colas_Class(MAX);
        col.aux = col.inicio;
        while(!col.vacio()){
            e = col.Elimina();
            col1.Adiciona(e);
            col2.Adiciona(e);
        }
        col.Restaura(col2);
        return col1;
    
    }
    
    //CONTAR ELEMENTOS DE LA COLA
    
    public int contar(){
        int contador = 0;
        int e;
        Colas_Class colaux = new Colas_Class(MAX);
        aux = inicio;

        while(!vacio()){
            e = Elimina();
            colaux.Adiciona(e);
            contador++;
        }
        this.Restaura(colaux);
        return contador;
        
    }
    
    public int suma_par(){
        int e,s;
        Colas_Class CA= new Colas_Class(MAX);
        s=0;
        aux=inicio;
        while(!vacio()){
            e=Elimina();
            CA.Adiciona(e);
            if(e%2==0){
                s=s+e;
            }
            
        }
        Restaura(CA);
        return (s);
    }
    

    //DADA UNA COLA SUMAR LOS PARES 
    public int SumaPares(){
        int e,s;
        Colas_Class CA= new Colas_Class(MAX);
        s=0;
        aux=inicio;
        while(!vacio()){
            e=Elimina();
            CA.Adiciona(e);
          if(e%2==0){
            s=s+e; 
          
        }
       
    }
    Restaura(CA);
       return(s);
    }
    
    public void EliminaPar(){
        Colas_Class CA = new Colas_Class(MAX);
        int e;
        CA.aux = CA.fin;
        while(!CA.vacio()){
            e = CA.Elimina();
            if(e %2 !=0){
                CA.Adiciona(e);
            }
            CA.Restaura(CA);
        
        }
    
    }
    
    public void EliminaImpar(){
        Colas_Class CA = new Colas_Class(MAX);
        int e;
        CA.aux = CA.fin;
        while(!CA.vacio()){
            e = CA.Elimina();
            if(e %2 !=1){
                CA.Adiciona(e);
            }
            CA.Restaura(CA);
        
        }
    
    }
    
    public void Rotar(int r){
        Colas_Class CA = new Colas_Class(MAX);
        int i,e;
        for(i=1; i<=r; i++){
            e = CA.Elimina();
            CA.Adiciona(e);
            String s = CA.Listar();
           
        }
    }
    
    public void ordenarCola(){
        Colas_Class CA= new Colas_Class(MAX);
        int em;
        while(!vacio()){
            em = BuscaMenor();
            CA.Adiciona(em);
            EliminaX(em);
        }
        while(!CA.vacio()){
            em = CA.Elimina();
            Adiciona(em);
        }
    
    }
    
}


