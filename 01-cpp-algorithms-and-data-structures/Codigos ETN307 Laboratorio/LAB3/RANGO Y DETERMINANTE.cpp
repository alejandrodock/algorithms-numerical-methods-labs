#include <iostream>
#include <stdio.h>
#include <stdlib.h>
#define DIM 3

using namespace std;

void imprimir_matriz (int matriz[DIM][DIM]){
    for (int i = 0; i < 3; i++){
        for (int j = 0; j < 3; j++){
            cout << " " << "[" << matriz[i][j] << "]";
        }
       cout << "\n";
    }
}

void leer_matriz(int matriz [DIM][DIM]){

    for (int i = 0; i < 3; i++){
        for (int j = 0; j < 3; j++){
            cout << "[" << i+1 << "]" << "[" << j+1 << "]: ";
            cin  >> matriz[i][j];
        }
    }
}
int determinante (int matriz[DIM][DIM]){
    int det = 0;

    det += matriz[0][0] * matriz[1][1] * matriz[2][2];
    det += matriz[0][1] * matriz[1][2] * matriz[2][0];
    det += matriz[0][2] * matriz[1][0] * matriz[2][1];

    det -= matriz[0][2] * matriz[1][1] * matriz[2][0];
    det -= matriz[0][1] * matriz[1][0] * matriz[2][2];
    det -= matriz[1][2] * matriz[2][1] * matriz[0][0];

    return det;
}
int rango2 (int matriz[DIM][DIM]){

    int det;
    int nonulos = 0;
    for ( int i = 0; i < DIM-1; i++){
        for (int j = 0; j < DIM -1 ; j++){
            det = (matriz[i][j]*matriz[i+1][j+1])-(matriz[i][j+1]*matriz[i+1][j]);
            if (det != 0){
                nonulos++;
            }
        }
    }
    if (nonulos != 0){
        return 1;
    }
    else{
        return 0;
    }
}

int nulidad (int matriz [DIM][DIM]){

    int nulos = 0;
    for (int i=0; i<DIM; i++){
        for (int j=0; j<DIM; j++){

            if (matriz[i][j] != 0)
                nulos++;
        }
    }
    return nulos;
}
int main(){
    int matriz[DIM][DIM];
    int det = 0, det2;
    int nulos = 0;

	cout << "\t\t\tCALCULADORA DEL RANGO Y DETERMINANTE";
   
    cout << "\nINTRODUCE LOS ELEMENTOS DE LA MATRIZ\n";

    leer_matriz(matriz);

    cout << "\nMostrando la matriz ingresada:\n";
    imprimir_matriz(matriz);

    // Calculo del determinante
    det = determinante(matriz);
    cout << "\nEl determinante de tu matriz es " << det;
    det2 = rango2(matriz);

    // Calculo del rango
    if (det != 0){
        cout << "\nTu matriz tiene rango 3.";
    }
    else if (det2 != 0){
        cout << "\nTu matriz tiene rango 2.";
    }
    else{
        nulos = nulidad(matriz);
        if (nulos == 0)
            cout << "\nLa matriz es nula (Rango 0)";
        else
            cout << "\nEl rango de tu matriz es 1.";
    }

    cout << endl << endl;
    system("PAUSE");return 0;
}