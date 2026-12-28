#include <iostream>
#include <math.h>
#include <stdio.h>
using namespace std;
#define PI 3.1416
int main(){
double A,B,C,a,b,c,K,L;//CASO DE TRES LADOS

cout<<"INGRESA EL VALOR DEL LADO a:\n";cin>>a;
cout<<"INGRESA EL VALOR DEL ANGULO B:\n";cin>>L;
cout<<"INGRESA EL VALOR DEL ANGULO A:\n";cin>>K;//Ingresamos el angulo en grados
	A = K*(PI/180); B = L*(PI/180);		//CONVERTIMOS A RADIANES
if((b*sin(A))/(a)>=(PI/2),(b*sin(A))/(a)<=-(PI/2)){//Recordemos los valores permitidos del arcoseno [-1,1]
	printf("ERROR MATEMATICO");
}
else{
	C = 180-K-L;//USAMOS K Y L PORQUE ESTAN EN GRADOS
	c = ((a*sin(C))/(sin(A)));
	b = ((a*sin(B))/(sin(A)));
	printf("El valor del angulo C es:\n");printf("%f",C);
	printf("\nEl valor del lado b es:\n");printf("%f",b);
	printf("\nEl valor del lado c es:\n");printf("%f",c);
	}
return 0;
}