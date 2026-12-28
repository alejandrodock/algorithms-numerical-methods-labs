#include <stdio.h>
#include <iostream>
using namespace std;
int main(){
//RECOGEMOS DATOS DE LA MATRIZ A
      int fA,cA,fB,cB,m,n,i,j;
      int matriz[10][10];
    
      printf("MATRIZ A\n");
      printf("ingrese el nro. de FILAS:\n");
      scanf("%d",&fA);
      printf("ingrese el nro. de COLUMNAS:\n");
      scanf("%d",&cA);
      matriz[1][1]=matriz[fA][cA];
      printf("la matriz A es de %d x %d\n",fA,cA);
      for(int i=0;i<fA;i++){
            for(int n=0;n<cA;n++){
            	printf("ingrese el valor de [%d][%d]: ",i+1,n+1);
            	scanf("%d",&matriz[i][n]);
         	}
      }
      printf("la matriz A es:\n");//DEVOLVEMOS LA MATRIZ ORDENADA
      for(int i=0;i<fA;i++){
        for(int n=0;n<cA;n++){
            printf("[%d]",matriz[i][n]);
            }
            printf("\n");
      }
//RECOGEMOS DATOS DE LA MATRIZ B
	  printf("MATRIZ B\n");
      printf("ingrese el nro. de FILAS:\n");
      scanf("%d",&fB);
      printf("ingrese el nro. de COLUMNAS:\n");
      scanf("%d",&cB);
      matriz[1][1]=matriz[fB][cB];
      printf("la matriz B es de %d x %d\n",fB,cB);
      for(int i=0;i<fB;i++){
            for(int n=0;n<cB;n++){
            	printf("ingrese el valor de [%d][%d]: ",i+1,n+1);
            	scanf("%d",&matriz[i][n]);
         	}
      }
      printf("la matriz B es:\n");//DEVOLVEMOS LA MATRIZ ORDENADA
      for(int i=0;i<fB;i++){
        for(int n=0;n<cB;n++){
            printf("[%d]",matriz[i][n]);
            }
            printf("\n");	
		}

			
                matriz[i][j]=matriz[fA][cA]+matriz[fB][cB];//la operacion 
                cout<<matriz[i][j]<<"\n";
       			}
       			
   			
              


	
	
	
	