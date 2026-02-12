import java.util.Scanner;
public class Taller1_1{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    int plat = 0, num_per, cost;
    do{
        System.out.println("Ingrese la cantidad de personas");
        num_per = scanner.nextInt();
     if (num_per > 0 && num_per <= 200){
            plat = 95;
        }
     else if (num_per > 200 && num_per <= 300){
            plat = 85;
        }
     else if (num_per > 300){
            plat = 75;
        }
        else {
            System.out.println("Ingrese un número > 0");
        }
    }while(num_per <= 0);
    cost = num_per * plat;
    System.out.println("El costo total de la cuenta es:"+ cost +"$");
}
}