#include <iostream>
#include <math.h>//LIBRERIA DE FUNCIONES MATEMATICAS PRINCIPALES
#include <stdio.h>
#define PI 3.1416  //DEFINIMOS LA CONSTANTE PI
using namespace std;
int main(){
int opcion;
float A,B,C,a,b,c,K,L,M,P,area;//Creamos las variables Angulos(MAYUSCULAS) y Lados(minusculas)
bool repetir = true;
do {
    system("cls");
    cout << "RESOLUCION DE UN TRIANGULO OBLICUANGULO\n";
	cout<<"\nNOMBRE: IVAN ALEJANDRO MENDOZA MENDOZA";
	cout<<"\nMATERIA: ETN307L LAB. DE PROGRAMACION";
    cout << "\nSELECCIONE UNA OPCION:" << endl;
    cout << "\n1.DADO TRES LADOS:";
    cout << "\n2.DADO DOS LADOS Y UN ANGULO:" ;
    cout << "\n3.DADO UN LADO Y DOS ANGULOS:" ;
    cout << "\n4.DADO TRES ANGULOS:" ;
    cout << "\nIngrese una opcion: ";cin >> opcion;
    
    switch (opcion) {//CREAMOS UN MENU DE OPCIONES
        case 1:
            cout<<"INGRESA EL VALOR DEL LADO a:\n";cin>>a;
			cout<<"INGRESA EL VALOR DEL LADO b:\n";cin>>b;
			cout<<"INGRESA EL VALOR DEL LADO c:\n";cin>>c;	//Ingresamos los datos de Tres lados
			//Recordemos los valores permitidos del arcocoseno [-0.5,0.5]
			if(((pow(b,2)+pow(c,2)-pow(a,2))/(2*b*c))>=1,((pow(b,2)+pow(c,2)-pow(a,2))/(2*b*c))<=-1){
				printf("ERROR MATEMATICO");}
			else if(((pow(a,2)+pow(c,2)-pow(b,2))/(2*a*c))>=0.5,((pow(a,2)+pow(c,2)-pow(b,2))/(2*c*a))<=-0.5){
				printf("ERROR MATEMATICO");}
			else if(((pow(a,2)+pow(b,2)-pow(c,2))/(2*a*b))>=0.5,((pow(a,2)+pow(b,2)-pow(c,2))/(2*b*a))<=-0.5){
				printf("ERROR MATEMATICO");}
			else{  //Usando la ley de cosenos,NO OLVIDAR QUE C++ TRABAJA en RADIANES 
				A = acos((pow(b,2)+pow(c,2)-pow(a,2))/(2*b*c))*(180/PI);
				B = acos((pow(a,2)+pow(c,2)-pow(b,2))/(2*a*c))*(180/PI);
				C = acos((pow(b,2)+pow(a,2)-pow(c,2))/(2*b*a))*(180/PI);
				printf("El valor del angulo A es:\n");printf("%.2f",A);
				printf("\nEl valor del angulo B es:\n");printf("%.2f",B);
				printf("\nEl valor del angulo C es:\n");printf("%.2f",C);
				P = a+b+c; //PERIMETRO DEL TRIANGULO
		     	area = sqrt((P/2)*((P/2)-a)*((P/2)-b)*((P/2)-c)); //	AREA DEL TRIANGULO
				printf("\nEl valor del PERIMETRO es:\n");printf("%.2f",P);
				printf("\nEl valor del AREA es:\n");printf("%.2f",area);
				}             
            system("pause>nul"); // PAUSA DEL PROGRAMA
            break;
            
        case 2:
			cout<<"INGRESA EL VALOR DEL LADO a :\n";cin>>a;
			cout<<"INGRESA EL VALOR DEL LADO b :\n";cin>>b;
			cout<<"INGRESA EL VALOR DEL ANGULO A EN GRADOS:\n";cin>>K;//Ingresamos el angulo en grados
			//Usando la ley de senos,NO OLVIDAR QUE C++ TRABAJA en RADIANES 
				A = K*(PI/180);	//CONVERTIMOS A RADIANES
			if((b*sin(A))/(a)>=(PI/2),(b*sin(A))/(a)<=-(PI/2)){
			//Recordemos los valores permitidos del arcoseno [-1,1]
				printf("ERROR MATEMATICO");
			}
			else{
				B = asin((b*sin(A))/(a))*(180/PI);
				C = 180-K-B;//USAMOS K y B PORQUE ESTA EN GRADOS
				c = ((a*sin(C))/(sin(A)));
				printf("El valor del angulo B es:\n");printf("%.2f EN GRADOS",B);
				printf("\nEl valor del angulo C es:\n");printf("%.2f EN GRADOS",C);
				printf("\nEl valor del lado c es:\n");printf("%.2f",c);
				P = a+b+c; //PERIMETRO DEL TRIANGULO
		     	area = sqrt((P/2)*((P/2)-a)*((P/2)-b)*((P/2)-c)); //	AREA DEL TRIANGULO
				printf("\nEl valor del PERIMETRO es:\n");printf("%.2f",P);
				printf("\nEl valor del AREA es:\n");printf("%.2f",area);
				}                           
            system("pause>nul"); // PAUSA DEL PROGRAMA
            break;
            
        case 3:
            cout<<"INGRESA EL VALOR DEL LADO a:\n";cin>>a;
			cout<<"INGRESA EL VALOR DEL ANGULO B EN GRADOS:\n";cin>>L;
			cout<<"INGRESA EL VALOR DEL ANGULO A EN GRADOS:\n";cin>>K;//Ingresamos el angulo en grados
				A = K*(PI/180); B = L*(PI/180);		//CONVERTIMOS A RADIANES
				
			if(sin(C)<0,sin(A)<0,sin(B)<0,C<0){//TOMAMOS los valores positivos del seno 
				printf("ERROR MATEMATICO");
			}
			else{
				M = 180-K-L;//USAMOS K Y L PORQUE ESTAN EN GRADOS
				C = M*(PI/180);
				c = ((a*sin(C))/(sin(A)));
				b = ((a*sin(B))/(sin(A)));
				printf("El valor del angulo C es:\n");printf("%.2f",M);
				printf("\nEl valor del lado b es:\n");printf("%.2f",b);
				printf("\nEl valor del lado c es:\n");printf("%.2f",c);
				P = a+b+c; //PERIMETRO DEL TRIANGULO
		     	area = sqrt((P/2)*((P/2)-a)*((P/2)-b)*((P/2)-c)); //	AREA DEL TRIANGULO
				printf("\nEl valor del PERIMETRO es:\n");printf("%.2f",P);
				printf("\nEl valor del AREA es:\n");printf("%.2f",area);
				}                      
            system("pause>nul");            
            break;
            
        case 4:
            cout<<"INGRESA EL VALOR DEL ANGULO A:\n";cin>>K;
			cout<<"INGRESA EL VALOR DEL ANGULO B:\n";cin>>L;
			cout<<"INGRESA EL VALOR DEL ANGULO C:\n";cin>>M;//Ingresamos el angulo en grados
			cout<<"INGRESA EL VALOR DEL PERIMETRO:\n";cin>>P;
				A = K*(PI/180); B = L*(PI/180);	C = M*(PI/180);	//CONVERTIMOS A RADIANES
				
			if(sin(C)<0 && sin(A)<0 && sin(B)<0 && C<0 && (K+L+M)>180){//TOMAMOS los valores positivos del seno 
				printf("ERROR MATEMATICO");
			}
			else{
				a = ((P)/(1+(sin(B)/sin(A))+(sin(C)/sin(A))));
				b = ((P)/(1+(sin(A)/sin(B))+(sin(A)/sin(B))));
				c = P-a-b;	
				printf("\nEl valor del lado a es:\n");printf("%.2f",a);
				printf("\nEl valor del lado b es:\n");printf("%.2f",b);
				printf("\nEl valor del lado c es:\n");printf("%.2f",c);
		     	area = sqrt((P/2)*((P/2)-a)*((P/2)-b)*((P/2)-c)); //AREA DEL TRIANGULO
				printf("\nEl valor del PERIMETRO es:\n");printf("%.2f",P);
				printf("\nEl valor del AREA es:\n");printf("%.2f",area);
				}                      
            system("pause>nul");            
            break;
    }        
} while (repetir);
return 0;
}