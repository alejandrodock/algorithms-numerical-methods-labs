#include <iostream>

using namespace std;

int main(){
	int i,n;
	int ST = 0;
	cout<<"NOMBRE: IVAN ALEJANDRO MENDOZA MENDOZA\n";
	cout<<"INTRODUZCA EL VALOR DE N:\n";cin>>n;
	for(i=1;i<=n;i++){
		cout<<3*i<<" , ";
		ST = ST + 3*i;
	}
	cout<<"\nLA SUMATORIA ES: ";cout<<ST;
	return 0;
	}
