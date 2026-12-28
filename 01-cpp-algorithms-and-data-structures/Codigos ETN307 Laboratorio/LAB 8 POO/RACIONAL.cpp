#include <iostream>

using namespace std;

// FUNCION MAXIMO COMUN DIVISOR
int mcd (int x, int y){
     if (y == 0)
	  return x;
     else
	  return mcd (y, x % y);
}

//CLASE RACIONAL
class CRacional{

public:	 

     CRacional ();
     
     CRacional (int n, int d);
     ~CRacional ();

     int numerador () const;
     int denominador () const;
     double a_real () const;
     
     void asigna (int n, int d);
     void suma (const CRacional & a, const CRacional & b);
     void resta (const CRacional & a, const CRacional & b);
     void producto (const CRacional & a, const CRacional & b);
     
     void cociente (const CRacional & a, const CRacional & b);

private: 

     int num, den;  
     void normalizar ();
};

CRacional::CRacional (){
     num = 0;
     den = 1;
}


CRacional::CRacional (const int n, const int d){
     if (d != 0)
     {
	  num = n;
	  den = d;
	  normalizar ();
     }
}

CRacional::~CRacional (){
  
}


void CRacional::normalizar (){
     int maxcd;

    

     if (den < 0)
     {
	  den = -den;
	  num = -num;
     }

     // reduce la fraccion

     maxcd = mcd (abs (num), abs (den));
     num = num / maxcd;
     den = den / maxcd;
}

int CRacional::numerador () const {
     return num;
}

int CRacional::denominador () const{
     return den;
}

double CRacional::a_real () const {
     return double (num) / den;
}


void CRacional::asigna (int n, int d){
     if (d != 0)
     {
	  num = n;
	  den = d;
	  normalizar ();
     }
}

void CRacional::suma (const CRacional & a, const CRacional & b) {
     num = a.num * b.den + b.num * a.den;
     den = a.den * b.den;
     normalizar ();
}

void CRacional::resta (const CRacional & a, const CRacional & b){
     num = a.num * b.den - b.num * a.den;
     den = a.den * b.den;
     normalizar ();
}

void CRacional::producto (const CRacional & a, const CRacional & b){
     num = a.num * b.num;
     den = a.den * b.den;
     normalizar ();
}


void CRacional::cociente (const CRacional & a, const CRacional & b) {
     CRacional temp;

     
     if (b.num != 0){
	  temp.num = a.num * b.den;
	  temp.den = a.den * b.num;
	  temp.normalizar ();

	  num = temp.num;
	  den = temp.den;
     }
}


void lee (const char *mensaje, CRacional & r) {
     int a, b;

     cout << mensaje;
     cin >> a;
     cin >> b;
     r.asigna (a, b);
}

void escribe (const char *mensaje, const CRacional & r) {
     cout << mensaje;
     cout << r.numerador () << "/" << r.denominador () << "= " << r.
	  a_real () << endl;
}

int main (){

     CRacional x, y, z;

     cout << "--OPERACIONES BASICAS DE NUMEROS RACIONALES--" << endl;
     cout << "NOMBRE:IVAN ALEJANDRO MENDOZA MENDOZA" << endl << endl;

     do{

	  lee ("valor de x?\n", x);
	  escribe ("x= ", x);

	  lee ("valor de y?\n", y);
	  escribe ("y= ", y);

	  cout << endl;

	  z.suma (x, y);
	  escribe ("x+y= ", z);

	  z.resta (x, y);
	  escribe ("x-y= ", z);

	  z.producto (x, y);
	  escribe ("x*y= ", z);

	  z.cociente (x, y);
	  escribe ("x/y= ", z);


     }
     while (x.a_real () != 0.0);

}