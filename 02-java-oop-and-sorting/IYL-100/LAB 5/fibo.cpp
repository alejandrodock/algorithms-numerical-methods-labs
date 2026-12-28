#include <iostream>
using namespace std;

int main(){
	int i,n ,a=1, f=0;
	int ST = 0;
	cout<<"NOMBRE: IVAN ALEJANDRO MENDOZA MENDOZA\n";
	cout<<"INTRODUZCA EL NUMERO DE TERMINOS:\n";cin>>n;
	cout<<"LA SUCESION DE FIBONACCI ES:\n";
	for(i=1;i<=n;i++){
		cout<<f<<" , ";
		a = a+f;
		f = a-f;
		ST = a ;
	}
	cout<<"\nLA SUMATORIA ES: ";cout<<a-1;
	return 0;
	}
