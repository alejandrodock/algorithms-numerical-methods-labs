/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ecuacion;

/**
 *
 * @author Pc22
 */
public class ecuacion1 {

    private double A;
    private double B;
   

    public void pide_datos(double a, double b) {
        this.A = a;
        this.B = b;
       

    }

    public double calcular_suma() {
        double r = this.A+this.B;
        return (r);

    }
     public double calcular_resta() {
        double r1 = this.A-this.B;
        return (r1);

    }
      public double calcular_multiplicacion() {
        double r2 = this.A*this.B;
        return (r2);

    }
       public double calcular_division() {
        double r3 = this.A/this.B;
        return (r3);

    }
}

    