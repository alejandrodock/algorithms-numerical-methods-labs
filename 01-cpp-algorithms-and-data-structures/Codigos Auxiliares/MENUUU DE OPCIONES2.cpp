#include <iostream>
#include <cstdlib> 
#include <cmath>
#include <iomanip>
#include <ctime>
using namespace std;
int m,n;
void pausa();
int main(){

	int i,j,potencia,escalar;
	int matriz[m][n];
bool bandera=false;
char tecla;
do{
        system("cls");
        cin.clear();
        cout<< "\t\t\t\tOPERACIONES CON MATRICES PARTE DOS\n" << endl;
        cout<< "SELECCIONE UNA OPCION:" << endl << endl;
        cout << "\t1.POTENCIA ENESIMA DE UNA MATRIZ:" << endl;
        cout << "\t0 .- Salir" << endl << endl;
        cout << "Elije una opcion: ";
        cin >> tecla;
        system("cls");
		switch(tecla){
			case '1':
				cout<<"\t\t\t\t\tPOTENCIA DE UNA MATRIZ\n";
			    cout<<"\nFilas de la matriz:";cin >>m;
			    cout<<"Columnas de la matriz:";cin >>n;
			    cout<<"INGRESE DATOS DE LA MATRIZ :\n";
					 for(int i=0;i<m;i++){
					  for(int j=0;j<n;j++){
					   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
					    scanf("%d",&matriz[i][j]);
					  }
					 }
					 cout<<"La matriz A es:\n";
					 for(int i=0;i<m;i++){
					  for(int j=0;j<n;j++){
					   cout<<matriz[i][j]<<" ";
					  }		cout<<endl;
					 }
			    cout << "\nPOTENCIA A ELEVARSE: ";cin >> potencia;
			    cout << "\nLA MATRIZ RESULTANTE ES:\n";
			    for (int i = 0; i <m; i++){
			        cout << " | ";
			        for (int j = 0; j <n; j++){
			            cout << pow(matriz[i][j], potencia) << " ";
			        }
			        cout << " |\n";
			    }	
			pausa();
			break;
 
			case '0':
				bandera=true;
				//exit(1);
				break;
 
			default:
				system("cls");
				cout << "Opcion no valida.\a\n";
				pausa();
				break;
		}
    }while(bandera!=true);
 
    return 0;
}
 
void pausa()
{
    cout << "Pulsa una tecla para continuar...";
    getwchar();
    getwchar();
}