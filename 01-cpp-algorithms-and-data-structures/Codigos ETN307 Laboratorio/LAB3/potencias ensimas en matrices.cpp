#include <iostream>
#include <cmath>
#include <stdio.h>
using namespace std;
 
int main(){
    int m,n, potencia;
    cout<<"\t\t\t\t\tPOTENCIA DE UNA MATRIZ\n";
    cout<<"\nFilas de la matriz: ";cin >>m;
    cout<<"Columnas de la matriz:\n";cin >>n;
 
    int matriz[m][n];
 
    cout<<"INGRESE DATOS DE LA MATRIZ :\n";
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
				            	scanf("%d",&matriz[i][j]);
				  }
				 }
    cout << "\nPOTENCIA A ELEVARSE: ";cin >> potencia;
    cout << "\nLA MATRIZ RESULTANTE ES:\n";
    for (int i = 0; i <m; i++){
        cout << " | ";
        for (int j = 0; j <n; j++){
            cout << pow(matriz[i][j], potencia) << " ";
        }
        cout << " |\n";
    }
    return 0;
}