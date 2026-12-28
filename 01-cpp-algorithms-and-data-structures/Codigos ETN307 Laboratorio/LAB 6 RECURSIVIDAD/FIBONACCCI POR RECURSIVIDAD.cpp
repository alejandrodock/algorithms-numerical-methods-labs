##include <iostream>

using namespace std;


int fibo(int x){
	if(x==1 || x==2){
		return 1;
	}
	return fibo(x-1) + fibo(x-2);
	
	
}


int main(){
	int n;
	cout<<"INGRESE EL NUMERO De TERMINOS"<<endl;
	cin>>n;
	cout<<"LA SUCESION ES :"<<endl;
	cout<<"0 ,";
	for(int i=1;i<=n;i++){
		cout<<fibo(i)<<" ,";
		
	}

return 0;
}