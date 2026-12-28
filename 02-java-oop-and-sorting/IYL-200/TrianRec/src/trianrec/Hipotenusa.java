/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trianrec;

/**
 *
 * @author Pc24
 */
public class Hipotenusa {

    private double catetoA;
    private double catetoB;
    //GENERAMOS EL PROCEDIMIENTO QUE PERMITIRA INGRESAR LOS DATOS 

    public void pideDatos(double a, double b){
        this.catetoA = a;
        this.catetoB = b;

    }

    /*generamos la funcion que permite calcular la hipotenusa y nos devolvera el valor "r"
        no introducimos valores de entrada ya que esta detectara 
     */
    public double calcularHipo() {

        double r = Math.sqrt((this.catetoA * this.catetoA) + (this.catetoB * this.catetoB));

        return (r);
    }
    //FUNCION QUE PERMITE TOMAR LOS VALORES DE LAS HIPOTENUSAS Y SUMARLOS
    public double hallarSuma( double x, double y){
        double suma ;
        
        suma = x+y;
        return(suma);
        
    
    
    }
    
    

}
