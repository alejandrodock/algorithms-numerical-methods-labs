#include <iostream>
#include<string>

using namespace std;

int main(){
	int fila,columna;
	int Cantidad;
	cout << "Introduzca la dimension nxn de la matriz: ";
	cin >> Cantidad;
	
	fila = Cantidad;
	columna = Cantidad;
	
	//Creamos las matriz
	int A[fila][columna];
	string contenido = "";
	int serie = 1;
	int filita = 0;
	int columnita = 0;
	while(filita < fila){
		while(columnita < columna){
		  if(columnita < filita){
		    A[filita][columnita] = 0;
		    contenido = contenido + to_string(A[filita][columnita]) + "   ";
		  }else{
		    A[filita][columnita] = serie;
		    contenido = contenido + to_string(A[filita][columnita]) + "   ";
			  serie++;
		  }
			columnita++;
		}
		contenido = contenido + "\n";
		filita++;
		columnita = 0;
	}
	cout << contenido << endl;	
  return 0;
}