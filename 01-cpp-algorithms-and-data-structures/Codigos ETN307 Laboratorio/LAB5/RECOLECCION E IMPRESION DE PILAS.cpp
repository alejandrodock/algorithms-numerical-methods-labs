//LA ULTIMA PILA EN ENTRAR ES LA PRIMERA EN SALIR
//IVAN ALEJANDRO MENDOZA MENDOZA 
#include<iostream>
#include<conio.h>
#include<stdio.h>
using namespace std;
struct nodo{ 
	int nro;
    struct nodo * sgte;
};

typedef nodo *ptrPila;

void imprimir1(ptrPila);//IMPRIME LA PILA 1
void imprimir2(ptrPila);//IMPRIME LA PILA 2
void eliminaPila(ptrPila &);//REINICIA EL PROGRAMA
void push(ptrPila &, int);
void unirPilas(ptrPila , ptrPila );//UNION DE LAS PILAS
int pop(ptrPila &);

int main(void) { 
  ptrPila p1=NULL;
  ptrPila p2=NULL;
  ptrPila p=NULL;
int opc,n,valor,i;
do{
	
 cout<<"1)INGRESAR LAS PILAS:"<<endl;
 cout<<"2)VER LAS PILAS"<<endl;
 
 cout<<"4)SALIR"<<endl;
 cout<<"INGRESE UNA OPCION:  ";
 cin>>opc;
 switch(opc){
 case 1:cout<<"CUANTOS ELEMENTOS DESEA QUE TENGA LA PILA?"; cin>>n;
           cout<<"INGRESA LA PILA 1:"<<endl;
           for(i=0;i<n;i++){
		   printf(" ELEMENTO %d:",i+1);
           cin>>valor;
           push(p1,valor);
           }
           cout<<"INGRESA LA PILA 2:"<<endl;
           for(i=0;i<n;i++){
		   printf(" ELEMENTO %d:",i+1);
            cin>>valor;
      push(p2,valor);
            }
   break;

 case 2:cout<<"PILA 1"<<endl;
   imprimir1(p1);
         cout<<"PILA 2"<<endl;
   imprimir1(p2);
   break;

   case 3:
           cout<<"Pilas unidas"<<endl;
           unirPilas(p1,p2);
           break;
 }
}while(opc!=4);
}
//Función para insertar elementos en la pila
void push(ptrPila &p, int n){
 ptrPila q=new(struct nodo);
  q->nro=n;
  q->sgte=p;
  p=q;
}


void unirPilas(ptrPila p1, ptrPila p2){
  ptrPila q=p1;
  while(q->sgte!=NULL)
  q=q->sgte;
  q->sgte=p2;
}
//FUNCION PARA VER LOS ELEMENTOS DE LA PILA 
void imprimir(ptrPila p1){ 
	 while(p1!=NULL){
	 cout<<p1->nro<<endl;
	  p1=p1->sgte;
	 }
    cout<<endl;
}
void imprimir1(ptrPila p1){ 
	  while(p1!=NULL){
	  cout<<p1->nro<<endl;
	  p1=p1->sgte;
	  }
cout<<endl;
}
void imprimir2(ptrPila p2){ 
	  while(p2!=NULL){
	  cout<<p2->nro<<endl;
	  p2=p2->sgte;
	  }
cout<<endl;
}