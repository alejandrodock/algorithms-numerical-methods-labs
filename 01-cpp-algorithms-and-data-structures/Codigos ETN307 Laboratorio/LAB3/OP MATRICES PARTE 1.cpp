#include <iostream>
#include <math.h>//LIBRERIA DE FUNCIONES MATEMATICAS PRINCIPALES
#include <stdio.h>
#define MAX 10//MAXIMO PARA EL DETERMINANTE

using namespace std;

void mostrar_matriz(int matriz[][MAX], int orden);
int determinante(int matriz[][MAX], int orden);
int cofactor(int matriz[][MAX], int orden, int fila, int columna);//definimos las clases para determinante

int main(){
int opcion;//VARIABLE DE MENU 
int  i=0,j=0,k=0,n=0,m,s;//VARIABLES DE LOS BUCLE FOR
int matA[10][10], matB[10][10],matC[10][10];//VARIABLES DE ADICION Y PRODUCTO
int matriz[MAX][MAX];
int orden;//VARIABLES DEL DETERMINANTE
int potencia;//LA POTENCIA A ELEVARSE
float m1[10][10],coef,aux[10],elemento;//VARIABLES MATRIZ INVERSA
    bool repetir = true;
    do {
        system("cls");
        cout << "\t\t\t\tOPERACIONES CON MATRICES PARTE UNO\n";
        cout << "\nSELECCIONE UNA OPCION:\n";
        cout << "\n1.ADICION Y SUSTRACCION DE MATRICES A y B :";
        cout << "\n2.CALCULAR EL DETERMINANTE DE UNA MATRIZ:";
        cout << "\n3.PRODUCTO DE DOS MATRICES A y B:";
        cout << "\n4.HALLAR LA TRANSPUESTA DE UNA MATRIZ:";
        cout << "\n5.HALLAR LA INVERSA DE UNA MATRIZ:";
        cout << "\n6.FACTORIZACION DE LA FORMA -LU- DE UNA MATRIZ:";
    	cout << "\nIngrese una opcion:";
        cin >> opcion;
		system("cls");
		cout<<"\t\t\t\t\t";  //MENU DE OPCIONES
        switch (opcion){
            case 1:
				 cout<<"SUMA DE MATRICES A y B (MISMA DIMENSION) mxn\n";
				 cout<<"Ingrese m:\n";cin>>m;
				 cout<<"Ingrese n:\n";cin>>n;
				 
				 cout<<"INGRESE DATOS DE LA MATRIZ A:\n";
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
				            	scanf("%d",&matA[i][j]);
				  }
				 }
				 cout<<"INGRESE DATOS DE LA MATRIZ B\n"<<endl;
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
				            	scanf("%d",&matB[i][j]);
				  }
				 }
				 cout<<"La matriz A es:\n";
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   cout<<matA[i][j]<<" ";
				  }		cout<<endl;
				 }
				 cout<<"\n";
				 cout<<"La matriz B es:\n";
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   cout<<matB[i][j]<<" ";
				  } 	cout<<endl; 
				 }
				 cout<<"\n";
				 cout<<"La suma de las dos matrices es:"<<endl;
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   cout<<matA[i][j]+matB[i][j]<<" ";
				  }		cout<<endl;
				 }
				 cout<<"\n";
				 cout<<"La resta de las dos matrices es:"<<endl;
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   cout<<matA[i][j]-matB[i][j]<<" ";
				  }		cout<<endl;
				 }
            system("pause>nul"); // Pausa 
			break;
				
            case 2:
            	   cout << "DETERMINANTE DE UNA MATRIZ(nxn):\n";
            	   cout << "INGRESA LA DIMENSION n DE LA MATRIZ (maximo " << MAX << "): ";
				   cin >> orden;
				   while (orden < 0 || orden > MAX) {
				      cout << "\nEl orden de la matriz no puede ser mayor que " << MAX << endl;
				      cout << "Ingrese nuevamente el orden de la matriz: ";
				      cin >> orden;
				   }
				   cout << "\nINGRESE LOS ELEMENTOS DE LA MATRIZ:\n";
				   for (int i = 0; i < orden; i++) {
				      for (int j = 0; j < orden; j++){
				         printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
				            	scanf("%d",&matriz[i][j]);
				      }
				   }
				
				   cout << "\nLA MATRIZ ORDENADA ES:\n";
				   mostrar_matriz(matriz, orden);
				   
				   cout << "\nEl determinante es: " << determinante(matriz, orden) << endl;
				
				   cin.get();
				   cin.get();
				   return 0;
            	
            system("pause>nul"); // Pausa
            break;
                
            case 3:
            	cout<<"PRODUCTO DE MATRICES A(kxm) y B(mxn)\n";
            	cout<<"Ingrese k:\n";cin>>k;
				 cout<<"Ingrese m:\n";cin>>m;
				 cout<<"Ingrese n:\n";cin>>n;
				 
				 cout<<"INGRESE DATOS DE LA MATRIZ A:\n";
				 for(int i=0;i<k;i++){
				  for(int j=0;j<m;j++){
				   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
				            	scanf("%d",&matA[i][j]);
				  }
				 }
		
		    	cout<<"INGRESE DATOS DE LA MATRIZ B\n"<<endl;
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
				            	scanf("%d",&matB[i][j]);
				  }
				 }
			    for(int i=0; i<k; ++i)
			        for(int j=0; j<n; ++j)
			            matC[i][j] = 0;//INCIAMOS LA MATRIZ C EN CERO.
			    for(int i=0; i<k; ++i)
			        for(int j=0; j<n; ++j)
			            for(int z=0; z<m; ++z)
			                matC[i][j] += matA[i][z] *matB[z][j];//OPERACION
		
		    	cout<<"La matriz A es:\n";
				 for(int i=0;i<k;i++){
				  for(int j=0;j<m;j++){
				   cout<<matA[i][j]<<" ";
				  }		cout<<endl;
				 }
				cout<<"\n";
				 cout<<"La matriz B es:\n";
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   cout<<matB[i][j]<<" ";
				  } 	cout<<endl; 
				 }
		    	cout<<"\n";
				 cout<<"EL PRODUCTO DE MATRICES C es:\n";
				 for(int i=0;i<k;i++){
				  for(int j=0;j<n;j++){
				   cout<<matC[i][j]<<" ";
				  } 	cout<<endl; 
				 }
            system("pause>nul"); // Pausa
            break;  
            
			case 4:
            	cout<<"TRANSPUESTA DE UNA MATRIZ(mxn)\n";
				cout<<"Ingrese m:\n";cin>>m;
				cout<<"Ingrese n:\n";cin>>n;
				cout<<"INGRESE DATOS DE LA MATRIZ:\n";
				 for(int i=0;i<m;i++){
				  for(int j=0;j<n;j++){
				   printf("ingrese el valor de [%d][%d]: ",i+1,j+1);
				   scanf("%d",&matA[i][j]);
				  }
				 }
			    for (int i = 0; i < n; i++){
			        for (int j = 0; j < m; j++){
			            matB[i][j]=matA[j][i];
			        }
			    }
			    cout<<"\nLA MATRIZ ORDENADA ES :\n";
			    for (int i = 0; i < m; i++){
			        for (int j = 0; j < n; j++){
			          cout<<matA[i][j]<<" ";
			        }
			       cout<<"\n";
			    }
			    cout<<"\n\nLA MATRIZ TRANSPUESTA ES:\n";
			    for (int i = 0; i < n; i++){
			        for (int j = 0; j < m; j++){
			            cout<<matB[i][j]<<" ";
			        }
			       cout<<"\n";
			    }
            system("pause>nul"); // Pausa
            break; 
				  
			case 5:
			    cout <<"CALCULADORA DE INVERSAS DE MATRICES\n";
				cout <<"INTRODUZCA LA DIMENSION DE LA MATRIZ CUADRADA (nxn):\n";
				cin >> k;
				
				for (i=0;i<k;i++){
						for (j=0;j<k;j++){
							cout << "Ingrese el valor de [" <<i+1<<"]["<<j+1<<"]";
							cin >> m1 [i][j];
						}
					}
					cout<<"La matriz A es:\n";
						for(int i=0;i<k;i++){
							  for(int j=0;j<k;j++){
							   cout<<m1[i][j]<<" ";
							  }		
						cout<<endl;
						}
				for (i=0;i<k;i++){
					for(j=k;j<2*k;j++){
						if(i==(j-k))
							m1[i][j]=1;
						else
							m1[i][j]=0;
					}
				}
					for (s=0;s<k;s++){
						elemento=m1[s][s];
						for (j=0;j<2*k;j++)
							m1[s][j]=m1[s][j]/elemento;
			
						for(i=0;i<k;i++){
							if (i==s);
							else{
								coef= m1[i][s];
								for (j=0;j<2*k;j++)
									aux[j]=m1[s][j]*(coef*-1);
								for (j=0;j<2*k;j++)
									m1[i][j]=m1[i][j]+aux[j];
							}
						}
					}
				cout<<"\n\nLA MATRIZ INVERSA ES:\n";
				for (i=0;i<k;i++){
					for(j=k;j<2*k;j++){
						cout <<m1[i][j]<<" ";
					}
				cout << "\n";
				}   	
            system("pause>nul"); // Pausa
            break; 
				  
			case 6:
            	int i=0,j=0,k=0,n=0;
				cout << "\t\tDESCOMPOSICION LU\n";
				cout << "Ingresa el orden de la matriz: ";
				cin >> n;
				
					if(n<=1){
					   cout << "No ha ingresado un valor correcto. Cerrando el programa...";
					   return 0;} 
					else {
					    float A[n][n]={0}, B[n]={0}, X[n]={0}, L[n][n]={0}, Y[n]={0}, U[n][n]={0},sum=0;
					    cout << "La matriz es de " << n << "x" << n <<".\n";
						cout<<"INGRESE LOS COEFICIENTES DE LA MATRIZ";
					    cout <<endl;
					    for(i=0;i<n;i++){
					        for(j=0;j<n;j++){
					            std::cout << "Ingrese el termino["<<i+1<<"]["<<j+1<<"]: ";
					            std::cin >> A[i][j];
					        }
					    }
						cout <<endl;
					    for(i=0;i<n;i++){
					        for(j=0;j<n;j++)
					            if(i>j){
					              U[i][j]=0;
					            }
					            else if(i==j){
					              L[i][j]=1;    
					            } else{
					              L[i][j]=0;
					            }
					    }
					    for(i=0;i<n;i++){
					        for(j=0;j<n;j++){
					            sum=0;
					            if(i<=j){
					                for(k=0;k<n;k++){
					                    if(k!=i){
					                        sum=sum+L[i][k]*U[k][j];
					                    }else {
					                        U[i][j]=A[i][j]-sum;              
					                    }
					                }
					            } else{                 
					                for(k=0;k<n;k++){
					                    if(k!=j){
					                        sum=sum+L[i][k]*U[k][j];
					                    }
										else {
					                        L[i][j]=(A[i][j]-sum)/U[j][j];  
					                    }
					                }
					            }
					        }
					    }
					    printf("\nL =");
					    for(i=0;i<n;i++)
					    {
					        for(j=0;j<n;j++)
					            printf ("%10.2f",L[i][j]);
					            printf("\n   ");
					    }
					
					        printf("\nU =");
					    for(i=0;i<n;i++)
					    {
					        for(j=0;j<n;j++)
					            printf ("%10.2f",U[i][j]);
					            printf("\n   ");
					    }   
					}
            system("pause>nul"); // Pausa
            break;				   
    }       
} while (repetir);	 
return 0;
}
//DEFINICION DE CLASES PARA EL DETERMINANTE
void mostrar_matriz(int matriz[][MAX], int orden){
   cout << "Orden: " << orden << endl;
   for (int i = 0; i < orden; i++) {
      for (int j = 0; j < orden; j++) {
         cout << "\t" << matriz[i][j];
      }
      cout << "\n";
   }
}
int determinante(int matriz[][MAX], int orden){
   int det = 0.0;
   
   if (orden == 1) {
      det = matriz[0][0];
   } else {
      for (int j = 0; j < orden; j++) {
         det = det + matriz[0][j] * cofactor(matriz, orden, 0, j);
      }
   } 
   return det;
}
int cofactor(int matriz[][MAX], int orden, int fila, int columna){
   int submatriz[MAX][MAX];
   int n = orden - 1;
   int x = 0;
   int y = 0;
   for (int i = 0; i < orden; i++) {
      for (int j = 0; j < orden; j++) {
         if (i != fila && j != columna) {
            submatriz[x][y] = matriz[i][j];
            y++;
            if (y >= n) {
               x++;
               y = 0;
            }
         }
      }
   } 
return pow(-1.0, fila + columna) * determinante(submatriz, n);
}
//DEFINICION DE CLASES PARA EL DETERMINANTE