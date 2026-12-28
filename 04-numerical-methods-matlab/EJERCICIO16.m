clc
clear
fprintf('Introduzca la dimension del sistema:\n');
n=input('n=');
for i=1:n
    for j=1:n
        if i<j
            if i==1
                A(i,j)=1;
            else
                A(i,j)=0;
            end
        elseif i==j+1
            A(i,j)=-1;
        else
            A(i,i)=1;      
        end
    end
end
for i=1:n
    for j=1:n
        if abs(i-j)==1
            B(i,j)=-1;
        elseif i==j
            B(i,j)=2;
        else
            B(i,j)=0;
        end
    end
end
B(1,1)=1;
B(1,2)=0;
B(2,1)=0;
disp(A)
disp(B)
X=inv(A)*B*inv(A');
Z=(n^2/(n-1))*(X-eye(n));
disp(Z)