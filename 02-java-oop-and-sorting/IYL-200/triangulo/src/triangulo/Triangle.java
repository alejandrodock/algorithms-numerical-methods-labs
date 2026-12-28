/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package triangulo;

/*
 *
 * @author Pc22
 */
public class Triangle{
    private double base;
    private double altura;
     

        public Triangle(){
        this.base = 10;
        this.altura = 5;
        

        }
        
        public void AsignarValor(double b,double h){
         this.base = b;
         this.altura = h;
          
               
        }
        
        
        public double calcularArea(){
        
         double r=(this.base * this.altura)/2 ;   
            
         return r;
        
            
        }
         public double mayorArea(double a, double b, double c){
         double may=0;
         if(a>b && a>c ){
          
          may =a;
          
         }
        else if(b>a && b>c ){
          
          may =b;
           
         }
        else if(c>a && c>b ){
          
          may=c;
            
         }
        
        
        return may;
         
        
        }
        
        
        
        
}
