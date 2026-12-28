#include<iostream>
#define PI 3.1416
using namespace std ;
int main(){
 float radio,l,area,volumen;
 
 cout<<"\nIngrese el valor del radio:\n";
 cin>>radio;
 
 l=2*PI*radio;
 area= PI*radio*radio;
 volumen = (4/3)*PI*radio*radio*radio;

 cout<<"\nLA LONGITUD DE LA CIRCUNFERENCIA ES:\n "<<l;
 cout<<"\nEL AREA DE LA CIRCUNFERENCIA ES:\n "<<area;
 cout<<"\nEL VOLUMEN RESPECTO AL RADIO ES:\n "<<volumen;
 return 0;
}