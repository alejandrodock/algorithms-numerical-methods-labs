%GENERACION DE MATRIZ
clc
clear
fprintf('Introduzca la dimension de la matriz\n');
n=input('n=');
for i=1:n
    for j=1:n
        if i<j
            A(i,j)=j;
        elseif i==j
            A(i,j)=0;
        else
            A(i,j)=-j;
        end
    end
end
A(1,1)=1;
disp(A);
disp(det(A))