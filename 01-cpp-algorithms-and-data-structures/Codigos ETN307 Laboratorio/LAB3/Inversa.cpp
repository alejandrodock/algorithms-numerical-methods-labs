#include <iostream>
#include <stdio.h>
using namespace std;

int i,j, k, s;
float m1[10][10], coef, aux[10], elemento;
     
int main(){
	cout << "CALCULADORA DE INVERSAS DE MATRICES\n";
	cout << "INTRODUZCA LA DIMENSION DE LA MATRIZ CUADRADA (nxn):\n";
	cin >> k;
	
	for (i=0;i<k;i++){
			for (j=0;j<k;j++){
				cout << "Ingrese el valor de [" <<i+1<<"]["<<j+1<<"]";
				cin >> m1 [i][j];
			}
		}
		cout<<"La matriz A es:\n";
			for(int i=0;i<k;i++){
				  for(int j=0;j<k;j++){
				   cout<<m1[i][j]<<" ";
				  }		
			cout<<endl;
			}
	for (i=0;i<k;i++){
		for(j=k;j<2*k;j++){
			if(i==(j-k))
				m1[i][j]=1;
			else
				m1[i][j]=0;
		}
	}
		for (s=0;s<k;s++){
			elemento=m1[s][s];
			for (j=0;j<2*k;j++)
				m1[s][j]=m1[s][j]/elemento;

			for(i=0;i<k;i++){
				if (i==s);
				else{
					coef= m1[i][s];
					for (j=0;j<2*k;j++)
						aux[j]=m1[s][j]*(coef*-1);
					for (j=0;j<2*k;j++)
						m1[i][j]=m1[i][j]+aux[j];
				}
			}
		}
		cout<<"\n\nLA MATRIZ INVERSA ES:\n";
		for (i=0;i<k;i++){
			for(j=k;j<2*k;j++){
				cout <<m1[i][j]<<" ";
			}
		cout << "\n";
		}	           
	}