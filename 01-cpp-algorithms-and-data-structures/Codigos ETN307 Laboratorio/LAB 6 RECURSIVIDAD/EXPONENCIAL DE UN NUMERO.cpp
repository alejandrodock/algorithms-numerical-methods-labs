//IVAN ALEJANDRO MENDOZA MENDOZA
#include <iostream>
#include <cstdlib>
using namespace std;
double funcionexp (double x, int n);
double potencia (double x, int n);
double factorial (int n);
 
int main (void)
{
    int n;
    double x, expo;
    cout<<"INTRODUCE EL VALOR DE X(EXPONENTE)\n";
    cin>>x;
    cout<<"\n EL NUMERO DE TERMINOS QUE SE CONSIDERA EN LA SERIE"<<endl;
    cin>>n;
    cout<<endl<<endl;
    expo=funcionexp(x,n);
    cout<<expo;
    system("PAUSE");
    return 0;
}
 
 
double potencia (double x, int n)
{
    int h;
    double pote=1.0;
    for (h=1;h<=n;h++) pote*=x;
    return pote;
}
double factorial ( int n){
    int k;
    double fact=1.0;
    for (k=1;k<=n;k++)
    {
        fact*=k;
    }
    return fact;
}
double funcionexp (double x, int n)
{
    int z;
    double exp, sii;
    exp=0.0;
    sii=0.0;
    for (z=0;z<=n;z++)
    {
        exp=(potencia(x,n))/(factorial(n));
        sii+=exp;
    }
    return sii;
}