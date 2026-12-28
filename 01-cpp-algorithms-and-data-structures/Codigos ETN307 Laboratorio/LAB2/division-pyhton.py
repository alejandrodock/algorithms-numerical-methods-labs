import numpy 

  # p(x) = C1+ C2(X) + C3(X^2) hacia la derecha-->
px = (2, 1, 0)  #tomamos solo las constantes del polinomio
 
gx = (2, 1, 0) 
# funcion que devuelve el cociente y el residuo   
qx, rx = numpy.polynomial.polynomial.polydiv(px, gx) 
#devuelve el resultado solo en constantes    
print(qx) 
  
print(rx)