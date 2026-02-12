import java.util.Scanner;
public class Taller2_4{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    int i, j = -1, num, mod, sum = 0;
    int[] divisores = {0};
    System.out.println("Ingrese el número:");
    num = scanner.nextInt();
    for (i = 0; i < num - 1; i++){
        mod = num % i;
        if (mod == 0){
            j++;
            divisores[j] = i;
            sum += divisores[j];
        }
        else{
            break;
        }
    }
    if(sum == num){
        System.out.println("El número es perfecto \n Los números divisores de: "+ num +"son: ");
        for(i = 0; i <= j; i++){
            System.out.println("\n"+ divisores[i]);
        }
    }
    else{
        System.out.println("El número no es perfecto");
    }
}
}