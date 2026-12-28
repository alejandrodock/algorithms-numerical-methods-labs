/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package clase_iyl;

import javax.swing.JTextArea;

/**
 *
 * @author Pc22
 */
public class iyl_codigos {

    public void mostrar_matriz(int A[][], int n, int m, JTextArea jTextArea1) {
        int i, j;
        for (i = 0; i <= n - 1; i++) {
            for (j = 0; j <= m - 1; j++) {
                jTextArea1.append("[" + A[i][j] + "]");
            }
            jTextArea1.append("\n");
        }
    }

    public void genera_l(int A[][], int n) {
        int c = 1, l = n - 1, v = 0;
        int i, j;
        for (int k = 0; k < n; k++) {
            for (i = 0; i < l; i++) {
                A[i][k] = c;
                c = c + 1;
            }
            for (j = v; j < n; j++) {
                A[l][j] = c;
                c = c + 1;
            }
            l = l - 1;
            v = v + 1;
        }
    }

    public void genera_U(int A[][], int n) {
        int i, j;
        int c = 1, f = 0, g = n - 1;
        int nv = (n + 1) / 2;
        for (int k = 0; k < nv; k++) {
            for (i = 0; i <= g; i++) {
                A[i][k] = c;
                c = c + 1;
            }
            for (j = f + 1; j <= g; j++) {
                A[g][j] = c;
                c = c + 1;
            }
            for (i = g - 1; i >= 0; i--) {
                A[i][g] = c;
                c = c + 1;
            }
            f = f + 1;
            g = g - 1;
        }
    }

    public void genera_caracol(int A[][], int n) {
        int i, j;
        int c = 1, f = 0, g = n - 1;
        int nv = (n + 1) / 2;
        for (int k = 0; k < nv; k++) {
            for (i = f; i <= g; i++) {
                A[i][k] = c;
                c = c + 1;
            }
            for (j = f + 1; j <= g; j++) {
                A[g][j] = c;
                c = c + 1;
            }
            for (i = g - 1; i >= f; i--) {
                A[i][g] = c;
                c = c + 1;
            }
            for (j = g - 1; j >= f + 1; j--) {
                A[k][j] = c;
                c = c + 1;
            }
            f = f + 1;
            g = g - 1;
        }
    }

    public void generaReloj(int A[][], int n) {
        int i, j;
        int c = 1, f = 0, g = n - 1;
        int nv = (n + 1) / 2;
        for (int k = 0; k < nv; k++) {
            for (j = f; j <= g; j++) {
                A[k][j] = c;
                c = c + 1;
            }
            f = f + 1;
            g = g - 1;
        }
        if (n % 2 == 0) {
            f = nv - 1;
        } else {
            f = nv - 2;
        }
        g = nv;
        for (int k = nv - 1; k < n; k++) {
            for (j = g; j <= f; j++) {
                A[k][j] = c;
                c = c + 1;
            }
            g = g - 1;
            f = f + 1;
        }
    }
   
    
        public void genera_caracol_impar(int A[][], int n) {
        int i, j;
        int c = 1, f = 0, g = n - 1;
        int nv = (n + 1) / 2;
        for (int k = 0; k < nv; k++) {
            for (i = f; i <= g; i++) {
                A[i][k] = c;
                c = c + 2;
            }
            for (j = f + 1; j <= g; j++) {
                A[g][j] = c;
                c = c + 2;
            }
            for (i = g - 1; i >= f; i--) {
                A[i][g] = c;
                c = c + 2;
            }
            for (j = g - 1; j >= f + 1; j--) {
                A[k][j] = c;
                c = c + 2;
            }
            if(n%2==1){
            f = f + 1;
            g = g - 1;
            }
        }
    }

  public void matriz_impar( int matrizc[][],int columnas, int filas ) {
  boolean derecha = false, izquierda = true, abajo = false;
 
  int x = columnas, y = -1;

  for( int k = 1; k <= columnas * filas; k++ ) {
      
      if( derecha ) {
            y ++;
            if( y == 0 ) {
              y = columnas + 1; x --;
              izquierda = false;
              abajo = true;
            } 
            else if( matrizc[ x ][ y ] != 0 ) {
              y --; x ++;
              izquierda = false;
              abajo = true;
            }
    } 
      
      
   else if( izquierda ) {
            y ++;
            if( y == -1 ) {
              y = 0; x ++;
              izquierda = false;
            } 
            else if( matrizc[ x ][ y ] != 0 ) {
              y ++; x --;
              izquierda = false;
            }
    } 
   
    else if( abajo ) {
        x ++;
        if( x == filas ) {
          x = filas - 1; y --;
          abajo = false;
          izquierda = true;
        } else if( matrizc[ x ][ y ] != 0 ) {
          y --; x --;
          abajo = false;
          derecha = true;
        }
    }
    else {
        x --;
        if( x == -1 || matrizc[ x ][ y ] != 0 ) {
          x ++; y ++;
          derecha = true;
        }
    }

    matrizc[ x ][ y ] = k;
  }
   }
  
  
   public void matriz_impar11( int matrizc[][],int columnas, int filas ) {
  boolean derecha = true, izquierda = false, abajo = false;
 
  int x = 0, y = -1;

  for( int k = 1; k <= columnas * filas; k++ ) {
      
      if( derecha ) {
            y ++;
            if( y == columnas ) {
              y = columnas - 1; x ++;
              derecha = false;
              abajo = true;
            } 
            else if( matrizc[ x ][ y ] != 0 ) {
              y --; x ++;
              derecha = false;
              abajo = true;
            }
    } 
      
      
   else if( izquierda ) {
            y --;
            if( y == -1 ) {
              y = 0; x --;
              izquierda = false;
            } else if( matrizc[ x ][ y ] != 0 ) {
              y ++; x --;
              izquierda = false;
            }
    } 
   
    else if( abajo ) {
        x ++;
        if( x == filas ) {
          x = filas - 1; y --;
          abajo = false;
          izquierda = true;
        } else if( matrizc[ x ][ y ] != 0 ) {
          y --; x --;
          abajo = false;
          izquierda = true;
        }
    }
    else {
        x --;
        if( x == -1 || matrizc[ x ][ y ] != 0 ) {
          x ++; y ++;
          derecha = true;
        }
    }

    matrizc[ x ][ y ] = k;
  }
   }
  
  
  
  
  
  
  
  
  
  
  
  
  
  public void MatrizZigZag(int arr[][], int n, int m) {
    int row = 0, col = 0;
 
 
    boolean row_inc = false;
 

    int mn = Math.min(m, n);
    for (int len = 1; len <= mn; ++len) {
      for (int i = 0; i < len; ++i) {
        System.out.print(arr[row][col] + " ");
 
        if (i + 1 == len)
          break;
    
        if (row_inc) {
          ++row;
          --col;
        } else {
          --row;
          ++col;
        }
      }
 
      if (len == mn)
        break;

      if (row_inc) {
        ++row;
        row_inc = false;
      } else {
        ++col;
        row_inc = true;
      }
    }
 
    if (row == 0) {
      if (col == m - 1)
        ++row;
      else
        ++col;
      row_inc = true;
    } else {
      if (row == n - 1)
        ++col;
      else
        ++row;
      row_inc = false;
    }
 
    // Print the next half zig-zag pattern
    int MAX = Math.max(m, n) - 1;
    for (int len, diag = MAX; diag > 0; --diag) {
 
      if (diag > mn)
        len = mn;
      else
        len = diag;
 
      for (int i = 0; i < len; ++i) {
        System.out.print(arr[row][col] + " ");
 
        if (i + 1 == len)
          break;
 
        // Update row or col value according
        // to the last increment
        if (row_inc) {
          ++row;
          --col;
        } else {
          ++col;
          --row;
        }
      }
 
      // Update the indexes of row and col variable
      if (row == 0 || col == m - 1) {
        if (col == m - 1)
          ++row;
        else
          ++col;
 
        row_inc = true;
      }
 
      else if (col == 0 || row == n - 1) {
        if (row == n - 1)
          ++col;
        else
          ++row;
 
        row_inc = false;
      }
    }
  }
  
  public void invertirVector(String[] arreglo) {
    String temporal; // El elemento temporal del arreglo que vamos a intercambiar
    int longitudDeArreglo = arreglo.length;
    // Nota: al dividir entre 2, si es flotante, se pasa al entero anterior. P. ej.
    // 5 / 2 = 2
    for (int x = 0; x < longitudDeArreglo / 2; x++) {
      // Guardar el actual
      temporal = arreglo[x];
      // El índice de la otra mitad
      int indiceContrario = longitudDeArreglo - x - 1;
      // El valor actual es el valor contrario, el de la otra mitad
      arreglo[x] = arreglo[indiceContrario];
      // Y el de la otra mitad, es el que había en el actual originalmente
      arreglo[indiceContrario] = temporal;
    }
    // El arreglo ya está invertido internamente
  }
    
    public void invertirVecto(int[] arreglo, int n) {
    String temporal; // El elemento temporal del arreglo que vamos a intercambiar
   
    // Nota: al dividir entre 2, si es flotante, se pasa al entero anterior. P. ej.
    // 5 / 2 = 2
    for (int x = 0; x < n / 2; x++) {
      // Guardar el actual
      arreglo[x] = arreglo[n-1];
      // El índice de la otra mitad
      n=n-1;
 
    }
    // El arreglo ya está invertido internamente
    
    
  }
  
  
  
  
}
