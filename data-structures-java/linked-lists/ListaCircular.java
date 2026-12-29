/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listasjava;

/**
 *
 * @author Ivan Alejandro Mendoza Mendoza
 */
public class ListaCircular {
    
    public Nodo L=null;
    
    
    public void AdicionaInicio(double e){
        Nodo q = new Nodo();
        q.dato = e;
        if(L==null){
            q.Sgte =q;
            L=q;
        
        }
        else{
            Nodo r =L;
            while(r.Sgte != L){ 
                r=r.Sgte;
                
            }
            q.Sgte =L;
            r.Sgte = q;
            L=q;
        }   
    }
    
    
    public void AdicionaFinal(double e){
        Nodo q = new Nodo();
        q.dato = e;
        if(L==null){
            q.Sgte = L;
            L=q;
        }
        else{
            Nodo r= L;
            while(r.Sgte != null){
                r =r.Sgte;       
            }
            r.Sgte = q;
            q.Sgte = null;
        }
    }
    
    public String Mostrar(){
        String s = "";
        Nodo r= L;
        while(r != null){
            s= s+ " " + r.dato;
            r =r.Sgte; 
        }
       return (s);
    }
    
}

