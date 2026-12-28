
#include <iostream>
#include <math.h>
using namespace std;

int main(){
	int i,n ,a=1, f=0;
	int ST = 0;
	cout<<"NOMBRE: IVAN ALEJANDRO MENDOZA MENDOZA\n";
	cout<<"INTRODUZCA EL NUMERO DE TERMINOS:\n";cin>>n;
	cout<<"LA SUCESION ES:\n";
	for(i=1;i<=n;i++){
		cout<<pow((2),(i))<<" , ";
	
		
	}
		ST = ((2+pow(2,n))/2)*n ;
	cout<<"\nLA SUMATORIA ES: ";cout<<ST;
	
	return 0;
	}
