#include <iostream>
#include <stdio.h>
using namespace std;
int main(){
	int m,n;
    int matA[10][10],matB[10][10];
   cout<<"TRANSPUESTA DE UNA MATRIZ(mxn)\n";
				 cout<<"Ingrese m:\n";cin>>m;
				 cout<<"Ingrese n:\n";cin>>n;
				 
				 cout<<"INGRESE DATOS DE LA MATRIZ:\n";
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
				            	scanf("%d",&matA[i][j]);
				  }
				 }
    for (int i = 0; i < n; i++){
        for (int j = 0; j < m; j++){
            matB[i][j]=matA[j][i];
        }
    }
  cout<<"\nLA MATRIZ ORDENADA ES :\n";
    for (int i = 0; i < m; i++){
        for (int j = 0; j < n; j++){
          cout<<matA[i][j]<<" ";
        }
       cout<<"\n";
    }
 cout<<"\n\nLA MATRIZ TRANSPUESTA ES:\n";
    for (int i = 0; i < n; i++){
        for (int j = 0; j < m; j++){
            cout<<matB[i][j]<<" ";
        }
       cout<<"\n";
    }
    system("pause");
    return 0;
} 