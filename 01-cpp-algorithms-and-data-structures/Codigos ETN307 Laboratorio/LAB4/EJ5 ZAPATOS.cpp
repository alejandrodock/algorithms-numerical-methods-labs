
	#include <iostream>
#include <math.h>
using namespace std;

int main(){
	int total,n;
	int ST = 0;
	cout<<"\t\t\t\tBIENVENIDO A LA TIENDA DE ZAPATOS -PIECITOS FELICES-\n";
	cout<<"CUANTOS PARES DE ZAPATOS COMPRO?:\n";cin>>n;
	if(n<=10){
	 	total = n*80;
		cout<<"EL TOTAL A PAGAR ES:\n";cout<<total;
	}
	else if(n>10 && n <=20){
		total = n*0.9*80;
		cout<<"EL TOTAL A PAGAR ES:\n";cout<<total;
	}
	else if(n>20 && n <=30){
		total = n*0.8*80;
		cout<<"EL TOTAL A PAGAR ES:\n";cout<<total;
		
	}
	if(n>30){
		total = n*0.6*80;
		cout<<"EL TOTAL A PAGAR ES:\n";cout<<total;
	}

	
	cout<<"\nGRACIAS POR SU COMPRA EN PIECITOS FELICES HASTA PRONTO!!!";
	
	return 0;
	}
