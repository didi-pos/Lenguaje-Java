import java.util.Scanner;
public class Taller1_3{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    int minutos, dia = 0, turno = 0;
    double cost = 0;
    do{
        System.out.println("Ingrese la cantidad de minutos");
        minutos = scanner.nextInt();
     if (minutos > 0 && minutos <= 5){
            cost = 1 * minutos;
        }
     else if (minutos > 5 && minutos < 8){
            cost = minutos * 0.8;
        }
     else if (minutos >= 8 && minutos < 10){
            cost = minutos * 0.7;
        }
     else if (minutos > 10){
            cost = minutos * 0.5;
     }
        else {
            System.out.println("Ingrese un número > 0");
        }
    }while(minutos <= 0);
    do{
        System.out.println("Ingrese el dia, poniendo el numero de dia que es en la semana");
        dia = scanner.nextInt();
     if (dia == 7){
            cost = cost * 0.03;
        }
     else if (dia > 0 && dia < 7){
            cost = cost;
        }
     else {
            System.out.println("Ingrese un número del 1-7");
        }
    }while(dia <= 0 || dia >= 8);
    do{
        System.out.println("Ingrese que turno es: Matutino (1)  o Vespertino (2)");
        turno = scanner.nextInt();
     if (turno == 1){
            cost = cost * 1.15;
        }
     else if (turno == 2) {
            cost = cost * 1.1;
        }
     else {
        System.out.println("Ingrese 1 o 2");
     }
    }while(turno < 1 || turno > 2);
    System.out.println("El costo total de la llamada es:"+ cost +"$");
}
}