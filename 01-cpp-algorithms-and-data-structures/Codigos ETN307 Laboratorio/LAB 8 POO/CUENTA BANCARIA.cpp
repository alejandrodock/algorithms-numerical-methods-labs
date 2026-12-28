#include <iostream>
using namespace std;
//INICIO CLASE CUENTA
class cuentaRut {
public :
cuentaRut(){
this->nroCuenta = " ";
this->depositos = 0;
this->giros = 0;
}
cuentaRut(string nroCuenta, int depositos, int giros){
	this->nroCuenta = nroCuenta;
	this->depositos = depositos;
	this->giros = giros;
}
void setCuenta(string nroCuenta){
	this->nroCuenta = nroCuenta;
}
string getCuenta(){
	return this->nroCuenta = nroCuenta;
}
void setDepositos(int depositos){
	this->depositos = depositos;
}
int getDepositos(){
	return this->depositos = depositos;
}

void setGiros(int giros){
	this->giros = giros;
}
int getGiros(){
	return this-> giros = giros;
}
private:
	string nroCuenta;int depositos,giros;


};
//INICIO FUNCION PRINCIPAL
int main(){
	
	int depositos, giros, opcion = 0,saldo=0;
	cuentaRut cliente;
	cliente.setCuenta("195.03.236");
	system("cls");
	while(opcion == 0){
	cout<<" Numero de Cuenta = "<<cliente.getCuenta()<<endl;
	cout<<"    Menu de Operaciones   "<<endl;
	cout<<"1.-Deposito"<<endl;
	cout<<"2.-Giro"<<endl;
	cout<<"3.-Consulta de Saldo"<<endl;
	cout<<"9.-Terminar"<<endl<<endl;
	cout<<"Ingrese operacion deseada: ";
	cin>>opcion;
	if(opcion ==1){
	cout<<"Ingrese Monto a Depositar = ";
	cin>>depositos;
	cliente.setDepositos(depositos);
	saldo = saldo + depositos;
	cout<<"Se han depositado = "<<cliente.getDepositos()<<endl<<endl;
	system("pause");
	opcion = 0;
	}
	if(opcion ==2) {
	cout<<"Ingrese monto a girar = ";
	cin>>giros;
	if (giros>saldo) {
	cout<<"Saldo Insuficiente a girar"<<endl<<endl;
	system("pause");
	opcion=0; }
	else {
	cliente.setGiros(giros);
	saldo=saldo-giros;
	cout<<"Se ha girado = "<<cliente.getGiros()<<endl<<endl;
	system("pause");
	opcion = 0; }
	}
	if(opcion ==3){
	cout<<"Su saldo disponible es: ";
	cout<<saldo<<endl<<endl;
	system("pause");
	opcion = 0;
	}
	if(opcion == 9){
	opcion = 9;
	}
	system("cls");
	}
	
	system("pause");
}
