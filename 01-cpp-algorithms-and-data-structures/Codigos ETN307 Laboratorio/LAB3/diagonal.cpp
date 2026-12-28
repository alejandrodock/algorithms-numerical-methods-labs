#include<stdio.h>

int main() {

    int suma = 0;
    double promedio;
    int i, j, n;
    double aux;
    printf("Ingrese  el valor para una matriz: \n");
    scanf("%d", &n);
    int matriz[n][n], cf, cc;
    printf("Ingrese la cantidad de filas: ");
    scanf("%d", &cf);
    printf("Ingrese la cantidad de columnas: ");
    scanf("%d", &cc);
    for (i = 0; i < cf; i++) {
        for (j = 0; j < cc; j++) {
            printf("Ingrese un valor [%d][%d]: \n ", i, j);
            scanf("%d", &matriz[i][j]);
        }
    }
    //imprimir matriz
    printf("\n\n");
    for (i = 0; i < cf; i++) {
        for (j = 0; j < cc; j++) {
            printf("%d  ", matriz[i][j]);
        }
        printf("\n");
    }
    //punto A mostar diagonal principal
    printf("La diagonal principal es: ");
    printf("\n");
    for (i = 0; i < cf; i++) {
        for (j = 0; j < cf; j++) {
            if (i == j)
                printf("%d \t\n", matriz[i][j]);

        }
    }
    for ( i = 0; i < cf; i++) {
        for ( j = 0; j < cf; j++) {
            if (i == j)
                suma = suma + matriz[i][j];
             aux = (i + j);
        }
    }
    printf("La suma de la diagonal principal es:  %d ",suma);

    promedio = suma / aux;

    printf("\n");

    printf("El promedio de la variable diagonal es: %g ",promedio);

}
