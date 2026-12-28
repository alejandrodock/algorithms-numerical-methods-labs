#include<stdio.h>

int main() {
    int i,j,m,n;
  
    printf("ENCONTRAR LA DIAGONAL PRINCIPAL DE UNA MATRIZ\n");
    printf("Ingrese la cantidad de filas:\n");
    scanf("%d", &m);
    printf("Ingrese la cantidad de columnas:\n");
    scanf("%d", &n);
    int matriz[m][n];
    for (i = 0; i < m; i++) {
        for (j = 0; j < n; j++) {
            printf("Ingrese un valor [%d][%d]:\n", i+1, j+1);
            scanf("%d", &matriz[i][j]);
        }
    }
    printf("\nLA MATRIZ ES:\n");
    for (i = 0; i < m; i++) {
        for (j = 0; j < n; j++) {
            printf("%d  ", matriz[i][j]);
        }
        printf("\n");
    }
    printf("LA DIAGONAL PRINCIPAL ES: ");
    printf("\n");
    for (i = 0; i < m; i++) {
        for (j = 0; j < m; j++) {
            if (i == j)
                printf("%d \t\n", matriz[i][j]);
        }
    }
return 0;
}