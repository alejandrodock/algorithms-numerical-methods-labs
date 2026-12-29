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
public class ColaCircular {
      public int MAX, C[],inicio,fin,aux;
    
    public ColaCircular(int n){
    MAX =n;
    C = new int[MAX];
    fin=0; inicio=0;
    }
    
    void crea(){
        inicio = 0; 
        fin = 0; 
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
    if ((fin+1)% MAX == inicio) {
        return true;
    }
    else{
        return false;
    }
    
    }
    
    public void Adiciona(int e){
        if(!lleno()){
            C[fin]=e;
           fin=(fin +1)%MAX;
        }
        else{
            JOptionPane.showMessageDialog(null,"Cola Llena");
        }
    }
    
    public int  Elimina(){
            int e=-1;
        if(!vacio()){
            e=C[inicio];
            inicio=(inicio+1)%MAX;
        }
        else{
            JOptionPane.showMessageDialog(null,"Cola Vacia");
        }
        return e;
    }
    
    public String Listar(){
        String s = "";
        int e;
       ColaCircular col_aux = new ColaCircular(MAX);
        aux=inicio;
        while(!vacio()){
            e=Elimina();
            col_aux.Adiciona(e);
            s =s + " " +e;
            
        }
       Restaura(col_aux);
       return (s);
    }
    
    public void Restaura(ColaCircular CA){
        int e;
        inicio=fin=aux;
        while(!CA.vacio()){
            e=CA.Elimina();
            Adiciona(e);
        }
       
    }
    
    public int BuscaMenor(){
        int e, m;
        aux = fin;
        m=Elimina();
        Adiciona(m);
            while(inicio != aux){
                 e=Elimina();
                 Adiciona(e);
                 if(e<m){
                     m=e;
                 }
            }
        return (m);
    
    }
    
    public void EliminaX(int x){
        int e;
        boolean SW= true;
        aux = fin;
        while(inicio != aux){
            e =Elimina();
            if(e != x && SW==true){
                Adiciona(e);
            }
            else{
                if(SW==true){
                    SW= false;
                }
                else{
                    Adiciona(e);
                }
            
            }
        
        }
    
    
    
    }
    
    
    public void Ordena(){
        ColaCircular CA = new ColaCircular(MAX);
        int em;
        
        while(!vacio()){
            em = BuscaMenor();
            CA. Adiciona(em);
            EliminaX(em);
        }
        while(!CA.vacio()){
            em = CA.Elimina();
            Adiciona(em);
        }

    }
    
    // elimina un elemento de la cola Circular
    void elimina_elemento(ColaCircular CC, int e) {
        if (!CC.vacio()) { 
            int principio_aux = 0, e1;
            principio_aux = CC.fin; 
            while (CC.inicio != principio_aux) {
                e1 = CC.Elimina(); 
                if (e1 != e) {
                    CC.Adiciona(e1); }
            } 
        } 
    } 
//elimina elementos repetidos
    
    void elimina_repetidos(ColaCircular CC) {
        int e; String s; 
        ColaCircular CCA = new ColaCircular(MAX);
        while (!CC.vacio()) { 
            e = CC.Elimina(); 
            elimina_elemento(CC, e);
            CCA.Adiciona(e);
        } 
        CC.Restaura(CCA);
    }
    
    void SumaCol(ColaCircular C1,ColaCircular C2,ColaCircular C3){
        int e1,e2,e3;
        C1.aux = C1.fin;
        C2.aux = C2.fin;
        while(C1.aux != C1.inicio){
            e1 = C1.Elimina();
            e2 = C2.Elimina();
        
        C1.Adiciona(e1);
        C2.Adiciona(e2);
        
        e3 = e1+e2;
        C3.Adiciona(e3);
        
        }
        
    
    
    }
    
    public int BuscarMenor(ColaCircular CC){
        int emenor = 0,e=0;
        int inicio_aux = 0;
        if(!CC.vacio()){
            inicio_aux = CC.fin;
            emenor = CC.Elimina();
            CC.Adiciona(e);
            while(CC.inicio != inicio_aux){
                e = CC.Elimina();
                CC.Adiciona(e);
                if(emenor> e){
                    emenor = e;
                
                }
            }
        
        }
        return emenor;
    }
    
    public void Rotar(ColaCircular CC , int r){
        int i,e;
        String s;
        for(i = 1; i<= r;i++){
            e = CC.Elimina();
            CC.Adiciona(e);
            s = CC.Listar();

        }
    }
    
    void elimina_negativos(ColaCircular CC) {
        if (!CC.vacio()) { 
            int principio_aux = 0, e1;
            principio_aux = CC.fin; 
            while (CC.inicio != principio_aux) {
                e1 = CC.Elimina(); 
                if (e1 >= 0) {
                    CC.Adiciona(e1); }
            } 
        } 
    }
    
        void elimina_multiplo( int mul) {
        int e; String s; 
        ColaCircular CC = new ColaCircular(MAX);
        while (!CC.vacio()) { 
            e = CC.Elimina(); 
                if(e%mul !=0){
                    CC.Adiciona(e);
                }
        } 
        CC.Restaura(CC);
    }
        
    public void InvertirCola(ColaCircular CC ){
        ColaCircular CAUX = new ColaCircular(MAX);
        int e;
        while(!CC.vacio()){
            e = CC.Elimina();
            CAUX.Adiciona(e);
            
        }
        while(!CAUX.vacio()){
            CC.Adiciona(CAUX.Elimina());
        }
        Restaura(CC);
    }    
    
        void elimina_primernegativo(ColaCircular CC) {
            int cont=0;
        if (!CC.vacio()) { 
            int principio_aux = 0, e1;
            principio_aux = CC.fin; 
            while (CC.inicio != principio_aux) {
                e1 = CC.Elimina(); 
                if (e1 >= 0) {
                    CC.Adiciona(e1);
                    if(e1 < 0){
                    cont = cont +1;
                    }
                }
                if(cont==1){
                    break;
                }
            } 
        } 
    }
    
    public static boolean esNumeroPerfecto(int numero) {
        if (numero <= 0) {
            return false; // El número debe ser mayor que cero
        }

        int sumaDivisores = 0;
        for (int i = 1; i <= numero / 2; i++) {
            if (numero % i == 0) {
                sumaDivisores += i;
            }
        }

        return sumaDivisores == numero;
    }
    
    void elimina_perfectos(ColaCircular CC) {
        if (!CC.vacio()) { 
            int principio_aux = 0, e1;
            principio_aux = CC.fin; 
            while (CC.inicio != principio_aux) {
                e1 = CC.Elimina(); 
                if (esNumeroPerfecto(e1) == false ) {
                    CC.Adiciona(e1); }
            } 
        } 
    }

    
    
    
}

