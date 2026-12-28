#include <iostream>
#include <cstdlib>
#include <cmath>
#include <iomanip>
#include <ctime>
using namespace std;
int opcion;
int m,n,potencia,escalar;
int main(){
int matriz[m][n];
bool repetir = true;
do {
        system("cls");
        cout << "\t\t\t\tOPERACIONES CON MATRICES PARTE DOS\n";
        cout << "\nSELECCIONE UNA OPCION:" << endl;
        cout << "\n1.POTENCIA ENESIMA DE UNA MATRIZ:";
        cout << "\n2.MULTIPLICACION DE UNA MATRIZ POR UN ESCALAR(CONSTANTE)";
        cout << "\n3.holaa";
    	cout << "\nIngrese una opcion:";
        cin >> opcion;
        system("cls");
        switch (opcion) {
            case 1:
            	cout<<"\t\t\t\t\tPOTENCIA DE UNA MATRIZ\n";
			    cout<<"\nFilas de la matriz: ";cin >>m;
			    cout<<"Columnas de la matriz:\n";cin >>n;
			    cout<<"INGRESE DATOS DE LA MATRIZ :\n";
							 for(int i=0;i<m;i++){
							  for(int j=0;j<n;j++){
							   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
							    scanf("%d",&matriz[i][j]);
							  }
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
            system("pause>nul"); // Pausa 
			break;
			
            case 2:
			 	printf( "\t\t\t\tMULTIPLICACION DE UNA MATRIZ POR UN ESCALAR");
			    printf( "\nFilas de la matriz: ");
			    scanf( "%d", &m );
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
			        printf( "\n " );
			        for( int j=0;j<n; j++) {
			            printf("%d ",matriz[i][j]);
			        }
			    }
			    printf("\n");
            system("pause>nul"); // Pausa
            break;
            
            
            	
            	
            	
            	
            	
            	
            	
            	
            	
            
        }        
    } while (repetir); 
    return 0;
}