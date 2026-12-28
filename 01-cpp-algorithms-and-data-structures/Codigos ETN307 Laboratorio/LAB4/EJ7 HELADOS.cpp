#include <iostream>
#include <cstdlib>
using namespace std;
int main()
{
    int opcion , n,d1,d2,d3;
    bool repetir = true;
    do {
        system("cls");
        cout << "\t\t\tBIENVENIDO A HELADERIAS EL OSITO POLAR" << endl;
        cout << "\nDINOS QUE TIPO DE MEMBRESIA ERES:";
        cout << "\n1.MEMBRESIA TIPO A:";
        cout << "\n2.MEMBRESIA TIPO B:";
        cout << "\n3.MEMBRESIA TIPO C:";
    	cout << "\nIngrese una opcion: ";
        cin >> opcion;
        
        switch (opcion) {
            case 1:
            	cout << "\nTU DESCUENTO EN CADA COMPRA ES DEL 10%";
                    
                system("pause>nul"); // Pausa 
				break;
            case 2:
            	cout << "\nTU DESCUENTO EN CADA COMPRA ES DEL 15%";
                system("pause>nul"); // Pausa
                break;
                case 3:
            	cout << "\nTU DESCUENTO EN CADA COMPRA ES DEL 20%";
                system("pause>nul"); // Pausa
                break;
            case 0:
            	repetir = false;
            	break;
        }        
    } while (repetir);
	 
    return 0;
}