/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio1;

/**
 *
 * @author HP
 */
public class Empleado {
    private String name;
    private int numero;
    
    public void asignar_nombre ( String name){
        this.name=name;
    }
    public void asignar_numero( int num){
        this.numero=num;
    }

    public String mostrar_nombre(){
        String r = this.name;
        return(r);
    }
    public int mostrar_numero(){
        int r1 = this.numero;
        return(r1);
    }
}
