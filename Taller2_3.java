import java.util.Scanner;
public class Taller2_3{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    int x = 1, num_per, estatura, prom, memory = 0;
    System.out.println("Ingrese la cantidad de personas para registrar la altura");
    num_per = scanner.nextInt();
    do { 
        System.out.println("Estatura de la persona "+ x +" en cm: ");
        estatura = scanner.nextInt();
        x ++;
        memory += estatura;
    } while (x > num_per);
    prom = memory / num_per;
    System.out.println("El promedio del estatura de las "+ x +" personas es: "+ prom);
}
}