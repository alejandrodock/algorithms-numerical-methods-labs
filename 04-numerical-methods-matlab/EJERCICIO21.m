clc
clear
fprintf('Introduzca la matriz de coeficientes DIAGONALMENTE DOMINANTE:\n');
a=input('A=');
fprintf('Introduzca el vector de terminos independientes, no se olvide transponer\n');
b=input('B=');
n=length(a);
for m=1:n
    x(m,1)=0;
end
for i=1:150
    for k=1:n
        sum=b(k);
        for j=1:n
            if j==k
            else
                sum=sum-a(k,j)*x(j,i);
            end
                x(k,i+1)=sum/a(k,k);
        end
    end
end