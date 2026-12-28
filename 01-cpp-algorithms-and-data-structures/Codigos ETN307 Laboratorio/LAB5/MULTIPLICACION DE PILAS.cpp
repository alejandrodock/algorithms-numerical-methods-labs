#include<iostream>
#include<conio.h>
#include<string.h>

#define lim 100

using namespace std;

struct nodo{
 int nro;
 struct nodo*sgte;
 };
 
typedef struct nodo *pila;
void imprimir(pila);//FUNCION PARA IMPRIMIR LA PILA
void push(pila &,int);//FUNCION PARA ALMACENAR LA PILA

int main(){
pila p=NULL;
int i,n,k,y,v[lim];
cout<<"CONSTANTE A MULTIPLICAR A LA PILA: ";
cin>>k;
cout<<"NUMERO DE ELEMENTOS DE LA PILA:";
cin>>n;
for(i=0;i<n;i++){
 cout<<"Elemento ["<<(i+1)<<"]:";
 cin>>v[i];
 y=k*v[i];
 push(p,y);
}
cout<<"LA PILA MULTIPLICADA ES:"<<endl;
imprimir(p);
getch();
}
void imprimir(pila p){
 while(p!=NULL)
 {
 cout<<p->nro<<endl;
 p=p->sgte;
}
cout<<endl;
}
void push(pila &p, int n){
 pila q=new (struct nodo);
 q->nro=n;
 q->sgte=p;
 p=q;
}
