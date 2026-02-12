import java.util.Scanner;
public class Taller1_2{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    int pasaje = 0, num_alu, cost = 0;
    do{
        System.out.println("Ingrese la cantidad de alumnos");
        num_alu = scanner.nextInt();
     if (num_alu >= 100){
            pasaje = 65;
            cost = num_alu * pasaje;
        }
     else if (num_alu > 50 && num_alu <= 99){
            pasaje = 70;
            cost = num_alu * pasaje;
        }
     else if (num_alu > 30 && num_alu <= 49){
            pasaje = 95;
            cost = num_alu * pasaje;
        }
     else if (num_alu > 0 &&num_alu < 30){
            cost = 4000;
     }
        else {
            System.out.println("Ingrese un número > 0");
        }
    }while(num_alu <= 0);
    System.out.println("El costo total del pasaje es:"+ cost +"$");
}
}