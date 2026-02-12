import java.util.Scanner;
public class Taller2_2{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    double i = 0, mem_in, mem_need;
    System.out.println("Ingrese el almacenamiento de los datos que desea almacenar");
    mem_in = scanner.nextInt();
    do { 
        mem_need = Math.pow(2,i);
        i ++;
    } while (mem_need < mem_in);
    System.out.println("La memoria que se necesita debe ser de "+ mem_need +"GB");
}
}