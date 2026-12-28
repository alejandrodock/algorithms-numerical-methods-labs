/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package proyect2;

/**
 *
 * @author DELL
 */
public class edades {
    private double edad_pa;
    private double edad_ma;
    private double edad_hijo;
    public void asignar(double a,double b,double c){
        this.edad_pa=a;
        this.edad_ma=b;
        this.edad_hijo=c;
    }
    public double validar(){
        double a=this.edad_pa;
        double b=this.edad_ma;
        double c=this.edad_hijo; 
        double aux=0;
        if (b>=c+15 && a>=c+15 && c<=100 && b<=100 && a<=100){
            aux=1;
        }
        
        
        return(aux);
    }
    
    
    public double validarpapa(){
        double a=this.edad_pa;
        
        double c=this.edad_hijo; 
        double aux=0;
        if ( a>=c+15 && c<=100  && a<=100){
            aux=1;
        }
        
        
        return(aux);
    }
    
    public double validarmama(){
   
        double b=this.edad_ma;
        double c=this.edad_hijo; 
        double aux=0;
        if (b>=c+15 || b<=100 || b<=15 ) {
            aux=1;
        }
        
        
        return(aux);
    }
    
    
    public double validarhijo(){
   
       double b=this.edad_ma;
       double a=this.edad_pa;
        double c=this.edad_hijo; 
        double aux=0;
        if ( c<0 || c<=100 || c>b ||c >a ){
            aux=1;
        }
        
        
        return(aux);
    }
    
    
    
    public double calcular(){
         double r=(this.edad_pa+this.edad_ma+this.edad_hijo)/3;
         return(r);
    }
}
