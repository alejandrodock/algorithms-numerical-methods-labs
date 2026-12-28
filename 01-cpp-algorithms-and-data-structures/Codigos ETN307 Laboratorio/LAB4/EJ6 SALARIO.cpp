#include <iostream>
#include <math.h>
using namespace std;

int main(){
	int total,n,ex=0;

	cout<<"\t\t\t\tBIENVENIDO EMPLEADO DEL MES!!!\n";
	cout<<"\nCUANTAS HORAS TRABAJO ESTA SEMANA?:\n";cin>>n;
	if(n<=40){
	 	total = n*20;
		cout<<"\nEL TOTAL A COBRAR ES:\n";cout<<total;
	}
	
	 else if(n>40){
		ex=n-40;
		total = n*20+ (ex*25);
		cout<<"\nTU SALARIO NORMAL ES:\n";cout<<n*20;
		cout<<"\nTU SALARIO POR HORAS EXTRAS ES:\n";cout<<ex*25;
		cout<<"\nEL TOTAL A COBRAR ES:\n";cout<<total;
	}

	
	cout<<"\nGRACIAS POR SU CONSULTA HASTA PRONTO!!!";
	
	return 0;
	}