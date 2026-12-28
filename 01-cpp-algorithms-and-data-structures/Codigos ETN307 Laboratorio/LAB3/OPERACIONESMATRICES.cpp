
#include<stdio.h>
#include<stdlib.h>
#include<math.h>

#define FILAS_MATRIZ 2
#define COLUMNAS_MATRIZ 2

void leer_matriz(int matriz[][COLUMNAS_MATRIZ], int n_filas, int n_columnas);
void imprimir_matriz(int matriz[][COLUMNAS_MATRIZ], int n_filas, int n_columnas);
void sumar_matrices(int matriz1[][COLUMNAS_MATRIZ],int matriz2[][COLUMNAS_MATRIZ], int n_filas, int n_columnas);
int main (){
	int contador,opcion;
	int x;
	
	int matriz1[FILAS_MATRIZ][COLUMNAS_MATRIZ];//Primera matriz
	int matriz2[FILAS_MATRIZ][COLUMNAS_MATRIZ];//Segunda matriz
	
	do{
 
		printf("INTRODUZCA UNA OPCION\n\n");
		printf("1. SUMA-MATRICES		 => \n");
		printf("2. RESTA-MATRICES	              	=> \n");
		printf("3. MULTIPLICACION-ESCALAR-MATRICES	=> \n");
		printf("4. PRODUCTO-MATRICES	                => \n");
		printf("5. SALIR\n\n");
		printf("Opcion: ");
		scanf("%d",&opcion);
		system ("cls");	
	}
	while (opcion<=0 || opcion>5);
 
	switch(opcion) {
    	case 1 : 
		printf("Digite la primera matriz: \n");
		leer_matriz(matriz1,FILAS_MATRIZ,COLUMNAS_MATRIZ);
		imprimir_matriz(matriz1,FILAS_MATRIZ,COLUMNAS_MATRIZ);
		
		printf("Digite la segunda matriz: \n");
		leer_matriz(matriz2,FILAS_MATRIZ,COLUMNAS_MATRIZ);
		imprimir_matriz(matriz2,FILAS_MATRIZ,COLUMNAS_MATRIZ);
		
		
		sumar_matrices(matriz1,matriz2,FILAS_MATRIZ,COLUMNAS_MATRIZ);
		
		printf("\n => EL RESULTADO DE LA SUMA DE MATRICES ES: \n");
		imprimir_matriz(matriz1,FILAS_MATRIZ,COLUMNAS_MATRIZ);
	
			 break;
	    case 2 : printf("\n => EL RESULTADO DE LA RESTA DE MATRICES ES: ");
			 break;
	    case 3 : printf("\n => EL RESULTADO DE LA MULTIPLICACION ESCALAR DE MATRICES ES: ");
			 break;
	     case 4 : printf("\n => EL RESULTADO DEL PRODUCTO DE MATRICES ES: ");
			 break;
	    case 5 : printf("\n => HASTA LUEGO !! \n");
			 return 0;
	}
 return 0;
}
void leer_matriz(int matriz[][COLUMNAS_MATRIZ], int n_filas, int n_columnas){
	int i, j;
	int valor_leido;
	
	//Leemos la matriz del tama?o deseado, tomar en cuenta que la matriz viene como parametro
	for(i = 0; i < n_filas; i++){
		for(j = 0; j < n_columnas; j++){
			printf("Digite el numero para la posicion (%d,%d): ",(i+1),(j+1));
			scanf("%d",&valor_leido);	
			matriz[i][j] = valor_leido;	
		}
	}	
}

void imprimir_matriz(int matriz[][COLUMNAS_MATRIZ], int n_filas, int n_columnas){
	int i, j;

	for(i = 0; i < n_filas; i++){
		for(j = 0; j < n_columnas; j++){
			printf("%d, ",	matriz[i][j]);
		}
		printf("\n");
	}
	
	printf("\n");
}

void sumar_matrices(int matriz1[][COLUMNAS_MATRIZ],int matriz2[][COLUMNAS_MATRIZ], int n_filas, int n_columnas){
	int i, j;

	for(i = 0; i < n_filas; i++){
		for(j = 0; j < n_columnas; j++){
			matriz1[i][j] += matriz2[i][j];
		}
	}
}