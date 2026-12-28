#include <iostream>
#include <cstdlib>

using namespace std;
int main()
{
    int opcion , n,d1,d2,d3;
    bool repetir = true;
    do {
        system("cls");
        cout << "\nSELECCIONE UNA OPCION:" << endl;
        cout << "\n1.NUMERO DE IZQUIERDA A DERECHA-->:";
        cout << "\n2.NUMERO DE DERECHA A IZQUIERDA<--:";
    	cout << "\nIngrese una opcion:";
        cin >> opcion;
        
        switch (opcion) {
            case 1:
            	
                system("pause>nul"); // Pausa 
				break;
            case 2:
            	
                system("pause>nul"); // Pausa
                break;
            case 0:
            	repetir = false;
            	break;
        }        
    } while (repetir);
	 
    return 0;
}