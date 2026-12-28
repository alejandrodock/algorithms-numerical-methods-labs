//IVAN ALEJANDRO MENDOZA MENDOZA --MCD EN RECURSIVIDAD--
#include <iostream>
#include <conio.h>

using namespace std;
   
int MCD(int a,int b){  
	if(a>=b && a%b==0)//SI A ES DIVISIBLE ENTRE B
    return b;
    else
    return MCD(b,a%b);
   }

   int main(void){ 
     int n1,n2;
   cout<<"Ingrese el primer numero :";cin>>n1;
   cout<<"Ingrese el segundo numero :";cin>>n2;
   cout<<endl<<"El Maximo Comun Divisor es :"<<MCD(n1,n2);
      getch();
   }