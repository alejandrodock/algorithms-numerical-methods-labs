//IVAN ALEJANDRO MENDOZA MENDOZA
//EJEMPLO DE COLAS Y PUNTEROS

#include<iostream>
#include<conio.h>
using namespace std;
struct nodo{
    char nombre[20];
    int edad;
    struct nodo*sgte;
            };
struct cola{ 
	struct nodo*adelante;
    struct nodo*atras;
             };
void iniciar(struct cola&);
void encolar(struct cola&, struct nodo);
struct nodo desencolar(struct cola&);
void vercola(struct cola);
int main()
{int n,i;
 struct nodo cte;
 struct cola q;
 struct cola qI;
 struct cola qN;
 struct cola qJ;
 struct cola qA;
 struct cola qV;
 iniciar(q);
 iniciar(qI);
 iniciar(qN);
 iniciar(qJ);
 iniciar(qA);
 iniciar(qV);
 cout<<"INGRESE LA CANTIDA DE PERSONAS:";
 cin>>n;
 for(i=0;i<n;i++)
 {cout<<"NOMBRE:"; cin>>cte.nombre;
  cout<<"EDAD:"; cin>>cte.edad;
  encolar(q,cte);
 }
 cout<<"----COLA ORIGINAL----"<<endl;
 vercola(q);
 while(q.adelante!=NULL)
 {cte=desencolar(q);
  if(cte.edad>0 && cte.edad<=6)
   encolar(qI,cte);
  if(cte.edad>6 && cte.edad<=12)
   encolar(qN,cte);
  if(cte.edad>12 && cte.edad<=23)
  encolar(qJ,cte);
  if(cte.edad>23 && cte.edad<=50)
  encolar(qA,cte);
  if(cte.edad>50)
  encolar(qV,cte);
 }
 cout<<"BEBES"<<endl;
 vercola(qI);
 cout<<"NINIOS"<<endl;
 vercola(qN);
 cout<<"JOVENES"<<endl;
 vercola(qJ);
 cout<<"ADULTOS"<<endl;
 vercola(qA);
 cout<<"PERSONAS DFE EDAD AVANZADA"<<endl;
 vercola(qV);
 getch();
 }
void iniciar(struct cola&q)
 {q.adelante=NULL;
  q.atras=NULL;
 }
void encolar(struct cola &q,struct nodo cte)
    {
     struct nodo*p;
     p=new(struct nodo);
     *p=cte;
     p->sgte=NULL;
     if(q.adelante==NULL)
     q.adelante=p;
     else (q.atras)->sgte=p;
     q.atras=p;
    }
struct nodo desencolar(struct cola&q)
    {
     struct nodo*p;
     p=q.adelante;
     struct nodo n=*p;
     q.adelante=(q.adelante)->sgte;
     delete(p);
     return n;
    }
    void vercola(struct cola q)
     {
      struct nodo*p;
       p=q.adelante;
       while(p!=NULL)
       {cout<<p->nombre<<endl;
        p=p->sgte;
       }
       cout<<endl;
     }