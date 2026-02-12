import java.util.Scanner;
class Taller2_1{
public static void main(String[] args){
Scanner captura = new Scanner(System.in);
int cant_digits, n_1 = 0, digit, number;
double operation, memory = 0;
System.out.println("Ingrese el número: ");
number = captura.nextInt();
System.out.println("Ingrese la cantidad de dígitos de su número: ");
cant_digits = captura.nextInt();
do{
n_1 ++;
System.out.println("Escriba el digito "+ n_1);
digit = captura.nextInt();
operation =  Math.pow(digit,cant_digits);
memory = memory + operation;
}while(n_1 != cant_digits );
if(number == memory){
    System.out.println("El numero ingresado es un Número de Amstrong");
}
else{
    System.out.println("El número ingresado no es un Número de Amstrong");
}
}
}