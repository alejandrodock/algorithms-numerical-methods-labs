#include <iostream>
using namespace std;

struct nodo{
	int dato;
	nodo*siguiente;
} *primero, *ultimo;


void insertarNodo();
void desplegarCola();

int main(){
	insertarNodo();
	insertarNodo();
	insertarNodo();
	insertarNodo();
	insertarNodo();
	cout<<endl<< "LA COLA"<< endl;
	desplegarCola();
	
return 0;
}

void insertarNodo(){
	nodo* nuevo = new nodo();
	cout<<"ingrese el dato del nuevo nodo: ";
	cin>> nuevo->dato;
	
	if(primero==NULL){
		primero = nuevo;
		primero->siguiente =NULL;
		ultimo = primero;
	}else{
		ultimo->siguiente =nuevo;
		nuevo->siguiente =NULL;
		ultimo = nuevo;
	}
	cout<< endl << "NODO INGRESADO" << endl << endl;
}

void desplegarCola(){
	nodo* actual = new nodo();
	actual = primero;
	if(primero!=NULL){
		while(actual!=NULL){
			cout<< endl << "" <<actual->dato;
			actual = actual->siguiente;
		}
	}else{
		cout<< endl << "la cola esta vacia" << endl << endl;	
	}
}
