#include<iostream>
#include<stdio.h>

using namespace std;
int main(){
int i=0,j=0,k=0,n=0;

cout << "\t\t\tDESCOMPOSICION LU\n";
cout << "Ingresa el orden de la matriz: ";
cin >> n;

	if(n<=1){
	   cout << "No ha ingresado un valor correcto. Cerrando el programa...";
	   return 0;} 
	else {
	    float A[n][n]={0}, B[n]={0}, X[n]={0}, L[n][n]={0}, Y[n]={0}, U[n][n]={0},sum=0;
	    cout << "La matriz es de " << n << "x" << n <<".\n";
		cout<<"INGRESEV LOS COEFICIENTES DE LA MATRIZ";
	    cout <<endl;
	    for(i=0;i<n;i++){
	        for(j=0;j<n;j++){
	            std::cout << "Ingrese el termino["<<i+1<<"]["<<j+1<<"]: ";
	            std::cin >> A[i][j];
	        }
	    }
		cout <<endl;
	    for(i=0;i<n;i++){
	        for(j=0;j<n;j++)
	            if(i>j){
	              U[i][j]=0;
	            }
	            else if(i==j){
	              L[i][j]=1;    
	            } else{
	              L[i][j]=0;
	            }
	    }
	    for(i=0;i<n;i++){
	        for(j=0;j<n;j++){
	            sum=0;
	            if(i<=j){
	                for(k=0;k<n;k++){
	                    if(k!=i){
	                        sum=sum+L[i][k]*U[k][j];
	                    }else {
	                        U[i][j]=A[i][j]-sum;              
	                    }
	                }
	            } else{                 
	                for(k=0;k<n;k++){
	                    if(k!=j){
	                        sum=sum+L[i][k]*U[k][j];
	                    }
						else {
	                        L[i][j]=(A[i][j]-sum)/U[j][j];  
	                    }
	                }
	            }
	        }
	    }
	    printf("\nL =");
	    for(i=0;i<n;i++)
	    {
	        for(j=0;j<n;j++)
	            printf ("%10.2f",L[i][j]);
	            printf("\n   ");
	    }
	
	        printf("\nU =");
	    for(i=0;i<n;i++)
	    {
	        for(j=0;j<n;j++)
	            printf ("%10.2f",U[i][j]);
	            printf("\n   ");
	    }   
	}
}