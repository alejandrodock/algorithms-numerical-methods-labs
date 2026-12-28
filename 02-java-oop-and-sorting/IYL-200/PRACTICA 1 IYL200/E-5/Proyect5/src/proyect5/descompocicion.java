/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package proyect5;

/**
 *
 * @author DELL
 */
public class descompocicion {
    private int varA;
    public void asignar(int a){
        this.varA=a;
    }
    public int intercambio(){
        int z=this.varA;
        int x=this.varA;
        int q=this.varA;
        int p = 0,s,cont=0,elp,var1,var2=10,var3,var4,var5,var6;
        if(x%10==0){
            return(x);
        }else{
            
           
            s=z%10;
            z=z/10;
        int b = 0;
        while(z>0){
            p=z%10;
            z=z/10;
        }
        while(x>0){           
            p=x%10;
            x=x/10;
            cont=cont+1;
        }
        for(int i=2;i<cont;i++){
            var2=var2*10;
        }
        var1=q%var2;
        s=s*var2;
        var3=var1+s;
        var4=var3/10;
        var5=var4*10;
        var6=var5+p; 
         
        return(var6); 
       }
    }
    public int hallarDigito_m(){
        int x=this.varA;
        int z=this.varA;
        int V[]=new int [100];
        int i=1,k,p,cont=0,mayor,j;
       while(x>0){
           p=x%10;
           x=x/10;
           cont=cont+1;
       }
       while(z>0){
           V[i]=z%10;
           z=z/10;
           i=i+1;
       }
       System.out.print("vector= ");
       for(i=1;i<=cont;i++){
           System.out.print("["+V[i]+"],");
       }
       mayor=V[1];
       for(i=1;i<=cont;i++){
           if(V[i]>mayor){
               mayor=V[i];
           }
       }
        return(mayor);
    }
    public int hallarDigito_n(){
       int x=this.varA;
       int z=this.varA;
       int V[]=new int [100];
       int i=1,k,p,cont=0,menor,j;
       while(x>0){
           p=x%10;
           x=x/10;
           cont=cont+1;
       }
       while(z>0){
           V[i]=z%10;
           z=z/10;
           i=i+1;
       }
        
       menor=V[1];
       for(i=1;i<=cont;i++){
           if(V[i]<menor){
               menor=V[i];
           }
       }
        return(menor);
    }
    public int suma_de_pares(){
       int x=this.varA;
       int z=this.varA;
       int V[]=new int [100];
       int i=1,k,p,cont=0,r=0,j;
       while(x>0){
           p=x%10;
           x=x/10;
           cont=cont+1;
       }
       while(z>0){
           V[i]=z%10;
           z=z/10;
           i=i+1;
       }
       for(i=1;i<=cont;i++){
           if(V[i]%2==0){
               r=r+V[i];
           }
       }
       return(r);
    }
    public int fact_impares(){
       int x=this.varA;
       int z=this.varA;
       int V[]=new int [100];
       int i=1,k,p,cont=0,r=0,j,f=1,sf=0;
       while(x>0){
           p=x%10;
           x=x/10;
           cont=cont+1;
       }
       while(z>0){
           V[i]=z%10;
           z=z/10;
           i=i+1;
       }
       for(i=1;i<=cont;i++){
           if(V[i]%2==0){
                
           }else{
               for(j=1;j<=V[i];j++){
                 f=f*j;
           }
           sf=sf+f;
           f=1;
       }
     }
        return(sf);
    }
    public int primos(){
       int x=this.varA;
       int z=this.varA;
       int V[]=new int [100];
       int i=1,cp=0,p,cont=0,c=0,j;
       while(x>0){
           p=x%10;
           x=x/10;
           cont=cont+1;
       }
       while(z>0){
           V[i]=z%10;
           z=z/10;
           i=i+1;
       }
       for(i=1;i<=cont;i++){
            for(j=1;j<=V[i];j++){
                if (V[i]%j==0){
                    c=c+1;
                }
            }
            if(c==2){
                cp=cp+1;
            }
            c=0;
     }
        
        return(cp);
    }
}
