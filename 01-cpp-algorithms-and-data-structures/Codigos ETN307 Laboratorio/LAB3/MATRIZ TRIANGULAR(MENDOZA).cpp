
#include <iostream>
#include <cstdlib>
#include <iomanip>
#include <ctime>
using namespace std;
int m,n;
int main(){
	int i,j;
	srand(time(0));
	printf( "\t\t\t\tGENERACION DE MATRICES TRIANGULARES");
    printf( "\nFilas de la matriz: ");
    scanf( "%d", &m);
    printf( "Columnas de la matriz: ");
    scanf( "%d", &n);

	int matriz[m][n];
	
	printf( "MATRIZ TRIANGULAR SUPERIOR\n");
	for(int i=0;i<m;i++){
		for (int j =0;j<n ;j++){
			if(i>j){
				matriz[i][j] = 0;
			}else{
			matriz[i][j] =  1 + rand() % 10;	
			}
		}
	}
	for(int i=0;i<m;i++){
		for (int j=0;j<n ;j++){
			cout<<setw(3)<< matriz[i][j]<<" ";
		}cout<<endl;
	}	
	printf( "MATRIZ TRIANGULAR INFERIOR\n");
	for(int i=0;i<m;i++){
		for (int j =0;j<n ;j++){
			if(i<j){
				matriz[i][j] = 0;
			}else{
			matriz[i][j] =  1 + rand() % 10;	
			}
		}
	}
	for(int i=0;i<m;i++){
		for (int j=0;j<n ;j++){
			cout<<setw(3)<< matriz[i][j]<<" ";
		}cout<<endl;
	}
	
	
	return 0;
}