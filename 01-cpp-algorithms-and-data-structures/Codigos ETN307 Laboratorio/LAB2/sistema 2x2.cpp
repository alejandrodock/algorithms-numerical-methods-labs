#include <iostream>
using namespace std;

int main (void)
{
    float a, b,c,d,e,f,x,y,D;// D representa el valor del divisor comun D = (a*e-b*d)
    cout << "SISTEMA DE ECUACIONES LINEALES DE DOS VARIABLES:de la forma ax+by=c,dx+ey=f:\n";
    cout << "NOMBRE. IVAN ALEJANDRO MENDOZA MENDOZA\nMATERIA: ETN307L PROGRAMACION\n";
    cout << "Ingresa el valor de a: "; cin >> a;
    cout << "Ingresa el valor de b: "; cin >> b;
	cout << "Ingresa el valor de c: "; cin >> c;
    cout << "Ingresa el valor de d: "; cin >> d;
    cout << "Ingresa el valor de e: "; cin >> e;
    cout << "Ingresa el valor de f: "; cin >> f;
    
    printf("El sistema a resolver es:\n %.2fx +%.2fy = %.2f\n",a,b,c);
    printf("%.2fx +%.2fy = %.2f\n",d,e,f);
    D=a*e-b*d;
    x=0;
    y=0;
    if(D==0)
        cout << "INDETERMINACION:DIVISION POR CERO.\n" << endl;//CONDICION DE LA DIVISION POR CERO
    else
    {
        x=(c*e-b*f)/D;
        y=(a*f-c*d)/D;
    }
    cout << "Valor de x:\n " << x << endl;
    cout << "Valor de y:\n " << y << endl;
    cout << endl;
    system ("pause");
    return 0;
}