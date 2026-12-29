/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursividad;

/**
 *
 * @author Ivan Alejandro Mendoza Mendoza
 */
public class recursivo_class {
    int x;
     public long facto(int n){
      
        if(n==0){
            return(1);
        }else
            return(n*facto(n-1));
    }
    public long pot( long x, long y){
          if(y==0){
            return(1);
        }else
            return(x*pot(x,y-1));
    }
     public int MCD( int  x, int y){
         if(x==y){
         return(x);
     }else
         {
            if(x>y){ 
                 return (MCD(x-y,y));
                 }else{
                  return (MCD(x,y-x));
                 }
             }
     }
     
      public int MUL( int  A, int B){
          if(B==0){
            return(0);
        }else
            return(A+MUL(A,B-1));
      }
      public int DIV( int  A, int B){ 
          if(A<B){
             return(0);
        }else
            return(1+DIV(A-B,B));
      }  
        public int LONGITUD( int N){ 
              if(N==0){
                   return(0);
              }else
            return(1+LONGITUD(N/10));
        } 
        public int LOG( int N, int B){ 
            if(B>N){
            return(0);
            }else
           return(1+LOG(N/B,B));
        }
    //INVERTIR UN NUMERO RECURSIVAMENTE    
      
    public long invertir(int n){
        if (n == 0) { 
            return (0); 
        } else { 
            return (invertir(n / 10) + (n % 10) * (pot(10, LONGITUD(n) - 1))); 
        } 
    } 
    //convetir de base 10 a cualquier base(base x) 
    public long CAMBIABASE(int n ,int b){
        if (n < b){ 
            return (n); 
        } 
        else { 
            return (n % b + CAMBIABASE(n / b, b) * 10); 
        }
    }
    
    //sumar los elementos de un vector
    public long SUMAVECTOR(int N[],int E){
        if (E ==0){ 
            return (0); 
        } 
        else { 
            return (N[E-1] + SUMAVECTOR(N,E-1)); 
        }
        
    }   
        
         //sumar los elementos de un vector
    public int SUMAVECTORx(int V[],int n, int i,int s){
        if (i<n){ 
           s=s+V[i];
           i=i+1;  x= s;
           SUMAVECTORx(V,n,i,s);
            
        } 
      return(x);
        
    }   
       
    
}

