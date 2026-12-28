#include <iostream>
using namespace std;

int main(){
	double i,n;
	int F = 1;
	cout<<"NOMBRE: IVAN ALEJANDRO MENDOZA MENDOZA\n";
	cout<<"INTRODUZCA EL NUMERO:\n";cin>>n;
	for(i=1;i<=n;i++){
		F = F*i;
	}
	cout<<"\nEL FACTORIAL ES:";cout<<F;
	return 0;
	}
	
