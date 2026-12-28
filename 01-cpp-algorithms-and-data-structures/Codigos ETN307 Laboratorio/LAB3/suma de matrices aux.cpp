#include<iostream>
#include <stdio.h>
using namespace std;
int main(){
 int m,n;
 cout<<"SUMA DE MATRICES A y B (MISMA DIMENSION) mxn\n";
 cout<<"Ingrese m:\n";cin>>m;
 cout<<"Ingrese n:\n";cin>>n;
 
 int matA[10][10], matB[10][10];
 
 cout<<"INGRESE DATOS DE LA MATRIZ A:\n";
 for(int i=0;i<m;i++){
  for(int j=0;j<n;j++){
   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
            	scanf("%d",&matA[i][j]);
  }
 }
 cout<<"INGRESE DATOS DE LA MATRIZ B\n"<<endl;
 for(int i=0;i<m;i++){
  for(int j=0;j<n;j++){
   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
            	scanf("%d",&matB[i][j]);
  }
 }
 cout<<"La matriz 1 es:\n";
 for(int i=0;i<m;i++){
  for(int j=0;j<n;j++){
   cout<<matA[i][j]<<" ";
  }		cout<<endl;
 }
 cout<<"\n";
 cout<<"La matriz dos es:\n";
 for(int i=0;i<m;i++){
  for(int j=0;j<n;j++){
   cout<<matB[i][j]<<" ";
  } 	cout<<endl; 
 }
 cout<<"\n";
 cout<<"La suma de las dos matrices es:"<<endl;
 for(int i=0;i<m;i++){
  for(int j=0;j<n;j++){
   cout<<matA[i][j]+matB[i][j]<<" ";
  }		cout<<endl;
 }
 cout<<"\n";
 cout<<"La resta de las dos matrices es:"<<endl;
 for(int i=0;i<m;i++){
  for(int j=0;j<n;j++){
   cout<<matA[i][j]-matB[i][j]<<" ";
  }		cout<<endl;
 }
 cout<<"\n";
 cout<<"El producto de las dos matrices es:"<<endl;
 for(int i=0;i<m;i++){
  for(int j=0;j<n;j++){
   cout<<matA[i][j]*matB[i][j]<<" ";
  }		cout<<endl;
 }
 return 0; 
}