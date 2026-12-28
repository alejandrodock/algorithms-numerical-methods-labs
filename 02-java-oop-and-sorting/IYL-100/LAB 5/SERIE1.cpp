#include <iostream>
#include <math.h>

using namespace std;
int main(){
	int n, st=0, i=1;
	cout<<"IVAN ALEJANDRO MENDOZA MENDOZA";
	cout<<"\nINTRODUZCA EL NUMERO DE TERMINOS:";
	cin>>n;
	while(i<=n){
		st = st + i;
		cout<<" , "<<i;
		i =i+1;
	}
	cout<<"\nLA SUMATORIA ES :"<<st;
return 0;
}
