#include <iostream>
#include <cstdlib>

using namespace std;

int invertirNumero(int);

int main() {
 int num;
 cout<<"INGRESE EL NUMERO QUE DESEE INVERTIR: ";
 cin>>num;
 cout<<"EL NUMERO INVERTIDO ES: "<<invertirNumero(num)<<endl;
 return 0;
}

int invertirNumero(int num){
 int inv=0;
 while(num>0){
  inv=inv * 10 + (num % 10);
  num = num / 10;
 }
 return inv;
}