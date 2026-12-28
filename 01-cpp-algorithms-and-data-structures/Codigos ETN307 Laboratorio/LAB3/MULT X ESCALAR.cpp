#include <stdio.h>
#include <iostream>
 
int main(){
    int m,n, escalar;
 	printf( "\t\t\t\tMULTIPLICACION DE UNA MATRIZ POR UN ESCALAR");
    printf( "\nFilas de la matriz: ");
    scanf( "%d", &m);
    printf( "Columnas de la matriz: ");
    scanf( "%d", &n);
    printf( "Escalar a multiplicar: " );
    scanf( "%d", &escalar );
    int matriz[m][n];
 
    printf( "\nINGRESE LOS TERMINOS DE LA MATRIZ:\n" );
    for( int i = 0; i < m; i++ ){
        for( int j = 0; j <n; j++ ) {
            printf( "[%d][%d]: ",i+1,j+1);
            scanf("%d", &matriz[i][j]);
        } 
	}
    for(int i = 0; i <m; i++){
	
        for(int j = 0; j <n; j++){
            matriz[i][j] *= escalar;
        }
	}
   for( int i = 0; i <m; i++ ) {
        printf( "\n" );
        for( int j=0;j<n; j++) {
            printf("%d ",matriz[i][j]);
        }
    }
    printf(" \n");
    return 0;
}