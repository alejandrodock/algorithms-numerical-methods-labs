#include <iostream>
#include <stdlib.h>
#include <time.h>

int i , j, k;  //Indices para los ciclos For 
int m, n;     //Indices para fila y columna de la Matriz A (m = filas, n = columna)
int x, y;    //Indices para fila y columna de la Matriz B
int z, t;   //Indices para fila y columna de la Matriz C

int main(){
printf("OPERACIONES CON MATRICES");
printf("\nNOMBRE: IVAN ALEJANDRO MENDOZA MENDOZA\n");
   	// Ingresamos dimensiones de la Matriz A
	printf("\nMatriz A FILAS :  "); 
   	scanf("%d",&m);
   	printf("Matriz A COLUMNAS :  "); 
   	scanf("%d",&n);
   	printf("\n");
	int A[m][n];// variable de la matriz

	srand(clock()); // semilla para generar Numero alatorios 

    for (i = 0; i < m ; i++){
		for (j = 0; j < n; j++){
		
			A[i][j]= rand() %10;    // Funcion que asigna numeros aleatorios a cada elemento de la matriz (ver Pag. 138 de Programacion c y java deitel & deitel 4ta edicion)
			printf(" A[%d][%d] = %d  ", i+1, j+1, A[i][j]);			
    	}
  	printf("\n");
	}
	
												// Ingresando dado de la Matriz B
   	printf( " \n Matriz B FILAS :  "); 
   	scanf("%d",&x);
   	printf( " Matriz B COLUMNAS :  "); 
   	scanf("%d",&y);
   	printf("\n");

	int B[x][y];

    for (i = 0; i < x ; i++){
		for (j = 0; j < y; j++){
	
			B[i][j]= rand() %20;
			printf(" B[%d][%d] = %d  ", i+1, j+1, B[i][j]);			
    	}
  	printf("\n");
	}
												// Multiplicar la Matrices A y B y asignar en la matriz C					
	
	printf("\n Multiplicacion\n");
	if( n == x){      // Verificamos si la matrices se pueden multiplicar              
		int C[z = m][t = y];     // Asignamos el orden de la matriz C. Dudas http://www.ditutor.com/matrices/multiplicacion_matrices.html
 	    for (i = 0; i < z ; i++){
			for (j = 0; j < t; j++){
		      	 
				C[i][j]=0;
        		for(k=0;k<n;k++)
            		C[i][j]=C[i][j]+(A[i][k]*B[k][j]);	
		   	}
    	}
    	for (i = 0; i < z ; i++){  // Imprimimos las Matriz C resultante
			for (j = 0; j < t; j++)
				printf(" C[%d][%d] = %d  ", i+1, j+1, C[i][j]);			
		
    	printf("\n");}
	}
	else 
		printf("\n Las matrices no tienen los ordenes adecuados y por lo tanto no se pueden Multiplicar \n");

		
												// Sumar la Matrices A y B y asignar en la matriz D			

	printf("\n Suma\n");
 	if(m == n && x == y && m == x ){
 		int D[n][n];
	    for (i = 0; i < n ; i++){
			for (j = 0; j < n; j++){

				D[i][j]= A[i][j] + B[i][j];
				printf(" D[%d][%d] = %d  ", i+1, j+1, D[i][j]);			
    		}
  		printf("\n");
		}
	}
	else 
 	printf("\n Las matrices no son cuadradas o del mismo orden y por lo tanto no se pueden sumar\n");



printf("\n\n");
system("pause");
return 0;
};