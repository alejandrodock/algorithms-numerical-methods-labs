clc
fprintf('Se calculara el valor de e\n')
sum=1;
for i=1:200
    sum=sum+1/factorial(i);
end
fprintf('e=%2.20f\n',sum)  