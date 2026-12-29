/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listasjava;

/**
 *
 * @author Ivan Alejandro Mendoza Mendoza
 */
public class ListaClass {
    
    public Nodo L=null;
    
    
    public void AdicionaInicio(double e){
        Nodo q = new Nodo();
        q.dato = e;
        q.Sgte = L;//llevamos el puntero a la nueva direccion de memoria
        L = q;
        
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
    
    public void addantes(double x, double e){
        if(L != null){
            Nodo r = L;
            Nodo w = L;
            while(r.dato != e && r != null ){
                w=r;
                r =r.Sgte;   
            }
        if(r != null){
            if(r == L){
                AdicionaInicio(e);
            }
            else{
                Nodo q = new Nodo();
                q.dato = x;
                q.Sgte = r;
                w.Sgte = q;
            }
        }    
    
        }
    } 
    
    
        public void addantes2(double x, double e){
        if(L != null){
            Nodo r = L;
            Nodo w = L;
            while(r.dato != e && r != null ){
                w=r;
                r =r.Sgte;   
            }
        if(r != null){
            if(r == L){
                AdicionaInicio(e);
            }
            else{
                Nodo q = new Nodo();
                q.dato = x;
                q.Sgte = r;
                w.Sgte = q;
            }
        }    
    
        }
    } 
    
   
   //ELIMINAR INICIO
   public void EliminaInicio(){
       if(L != null){
           Nodo r=L;
           L = L.Sgte;
           r = null;
           
       
       }
   }     
    
   public void EliminaFin(){
       if(L != null){
           Nodo r=L;
           Nodo w= L;
           while(r.Sgte != null){
               w=r;
               r = r.Sgte;
               
           }
           r =null;
           w.Sgte = null;
           
       }
   } 
   
   public void EliminaX(double X){
       if(L != null){
           Nodo r = L;
           Nodo w = L;
           while(r.dato != X && r != null){
               w=r;
               r = r.Sgte;
           }
           
           if(r != null){
           if(r==L){
               EliminaInicio();
           }
           else{
             if(r.Sgte==null){
               EliminaFin();
           }  
           }
       }
           
           
   
   }
    
}
   public double SumaPar(){
       double s=0;
       Nodo r =L;
       while(r!=null){
           if(r.dato % 2 == 0){
               s = s +r.dato; 
           }  
            r = r.Sgte;
       }
   return(s);
   }
   
    public void EliminaPar2(){
       Nodo r =L;
        while(r!=null){
            if(r.dato % 2 == 0){
               EliminaX(r.dato); 
            }  
            else{
             r = r.Sgte;
            }
       }
    }
    
    public void ordena(){
       
        if(L != null){
           Nodo r= L;
           Nodo w=L;
           while(r.Sgte !=null){
               w = r.Sgte;
               while(w != null){
                   if(r.dato > w.dato){
                       double aux = w.dato;
                       w.dato = r.dato;
                       r.dato = aux;   
                   } 
                w =w.Sgte;   
               }    
            r =r.Sgte;
           }
        }
    }
   
   
  public void EliminaPares(){
      Nodo r=L;
      Nodo w=L;
      while(r!=null){
            if(L ==r && r.dato % 2 ==0){
                EliminaInicio();
                r=L;
            }
            else{
                if(r.Sgte ==null && r.dato % 2 ==0){
                    EliminaFin();
                    r=null;
                
                }
                else{
                    if(r.dato % 2==0){
                        EliminaX(r.dato);
                        r=w;
                    }
                    else{
                        w=r;
                       
                    }
                     r=r.Sgte;
                }
            }
      }
  
  }
  
  
  public void InsertaX(double x){
      if(L ==null){
          AdicionaInicio(x);
      
      }
      else{
      Nodo w=L;
      Nodo r=L;
      while(r != null && r.dato < x ){
          w=r;
          r=r.Sgte;
      }
      
      if(r==L){
          AdicionaInicio(x);
          
      }
      else{
          if(r==null){
              AdicionaFinal(x);
          
          }
          else{
              Nodo q = new Nodo();
              q.dato = x;
              w.Sgte = q;
              q.Sgte = r;
          }
      }
      }
      
  }    
      
   
   

}
