/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ecsgogrado;

/**
 *
 * @author Pc24
 */
public class SegundoGrado {
    private double A;
    private double B;
    private double C;
    
    
    public void pideDatos(double a, double b,double c){
        this.A = a;
        this.B = b;
        this.C = c;
    }
    public double calcularRaiz1() {

        double r = ((-this.B + Math.sqrt(Math.pow(this.B, 2)  -  (4*this.A*this.C)))/(2*this.A)) ;

        return (r);
    }
    public double calcularRaiz2() {

        double r2 = ((-this.B - Math.sqrt(Math.pow(this.B, 2)  -  (4*this.A*this.C)))/(2*this.A)) ;

        return (r2);
    }
    
    
    
    
}
