clc
clear
fprintf('METODO DE LA FALSA POSICION\n');
a=input('Introduzca el limite inferior: ');
b=input('Introduzca el limite superior: ');
syms x;
fprintf('Introduzca la funcion continua en el intervalo [%d,%d]\n',a,b);
f=input('f(x)=')   
fa=double(subs(f,a));
fb=double(subs(f,b));
if fa*fb<0
    fprintf('i\ta\t\t\tb\t\t\tm\t\t\tfa\t\t\tfb\t\t\tfm\n');
    for i=1:100
    fa=double(subs(f,a));
    fb=double(subs(f,b));
    m=(a*fb-b*fa)/(fb-fa);
    fm=double(subs(f,m));
    fprintf('%d\t%f\t%f\t%f\t%f\t%f\t%f\n',i,a,b,m,fa,fb,fm);
    if fb*fm<0
        a=m;
        b=b;
    else
        a=a;
        b=m;
    end    
    end   
else
    fprintf('NOOOOO hay raiz en el intervalo o no hay cambio de signo\n');
end