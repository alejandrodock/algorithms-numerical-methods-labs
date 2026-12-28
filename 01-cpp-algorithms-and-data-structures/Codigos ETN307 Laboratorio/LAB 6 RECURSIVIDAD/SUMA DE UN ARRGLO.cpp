#include <stdio.h>
int main() {
    int numeros[] = {1, 2, 54, 28, 11, 96,345,34,45454,45,45,45,4,545,442343,434,34};
    int longitud = sizeof numeros / sizeof numeros[0];
    int sumatoria = 0;//Aquí vamos a almacenar cada valor
    for (int x = 0; x < longitud; x++) {
        int numeroActual = numeros[x];
        // Sumar el número actual a la sumatoria
        sumatoria = sumatoria + numeroActual;
        // También se puede sumar de forma más simple:
        // sumatoria += numeroActual;
    }
    printf("La sumatoria es: %d", sumatoria);
    return 0;
}