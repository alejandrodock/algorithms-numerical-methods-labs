//IVAN ALEJANDRO MENDOZA MENDOZA
#include <iostream>
#include <conio.h>
using namespace std;
struct nodo{
     int valor;
     struct nodo* izq;
     struct nodo* der;//ALTERNANDO LA POSICION DE LOS ELEMENTOS
};
typedef struct nodo *ABB;

void inserta(ABB& ,int);//FUNCION QUE INGRESA LOS ELEMENTOS DEL ARBOL

void verarbol(ABB,int);//FUNCION QUE MUESTRA EL ARBOL
int buscar(ABB,int);//FUJNCION QUE BUSCA ELEMENTOS DEL ARBOL


int main(){
ABB arbol=NULL;
ABB subarbol=NULL;
int n,x,opc,a;
  do{
     cout<<"MENU PRINCIPAL"<<endl;
     cout<<"1.INGRESAR ELEMENTOS:"<<endl;
     cout<<"2.OBSERVAR EL ARBOL:"<<endl;
     cout<<"3.BUSCAR ELEMENTOS DEL ARBOL:"<<endl;
     cout<<"0.SALIR DEL PROGRAMA."<<endl;
     
     cout<<"INGRESE UNA OPCION: "<<endl;
     cin>>opc;
   switch(opc){
   case 1:{
    cout<<"INGRESE EL NUMERO DE ELEMENTOS DEL ARBOL: "<<endl;cin>>n;
    for(int i=0;i<n;i++){
        cout<<"INGRESE NUMERO "<<i+1<<" : ";cin>>x;
        inserta(arbol,x);
       }
    getch();
    break;
   }
   case 2:{
    cout<<"  visualizacion del arbol "<<endl<<endl;
    if(arbol!=NULL){
       verarbol(arbol,0);
      }
    else{
       cout<<"el arbol no tiene elementos";
      }
    getch();
    break;
   }
   case 3:{
   int elem,r;
   if(arbol!=NULL){
      cout<<"ingrese elemento a buscar: ";cin>>elem;
      r=buscar(arbol,elem);
      
	cout<<"elemento encontrado"<<endl;
    }
   else{
      cout<<" el arbol no tiene elementos";
     }
   getch();
   break;
   }


  }
 
    }while(opc!= 0);
}
void inserta(ABB &arbol,int x)
{
 if(arbol==NULL)
   {
    arbol=new(struct nodo);
    arbol->valor=x;
    arbol->izq=NULL;
    arbol->der=NULL;
   }
 else
  {
   if(x<arbol->valor) inserta(arbol->izq,x);
   else
     if(x>arbol->valor) inserta(arbol->der,x);
  }
}


void verarbol(ABB arbol, int nro)
{
 int i;
 if(arbol==NULL)return;
 verarbol(arbol->der,nro+1);
 for(i=0;i<nro;i++)
    cout<<" ";
    cout<<arbol->valor<<endl;
 verarbol(arbol->izq,nro+1);
}
int buscar(ABB arbol, int bus)
{
 ABB A1;
 A1=arbol;
 int i=0;
 while(A1!=NULL)
      {
       if(bus < A1->valor)
   {A1=A1->izq;
      i=i+1;}
       else
  if(bus > A1->valor)
   { A1= A1->der;
      i=i+1;
      }
   else
   return i;
       }
 return -1;
}