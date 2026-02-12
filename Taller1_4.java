import java.util.Scanner;
public class Taller1_4{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    int clave = 0 , mat_pri = 0;
    double man_obr = 0, fabr = 0, cost = 0, venta = 0;
    System.out.println("Escriba la clave del producto");
    clave = scanner.nextInt();
    System.out.println("Escriba el costo de la materia prima");
    mat_pri = scanner.nextInt();
    switch (clave){
        case 3, 4: man_obr = mat_pri * 0.75; break;
        case 1, 5: man_obr = mat_pri * 0.8; break;
        case 2, 6: man_obr = mat_pri * 0.85; break;
    }
    switch (clave){
        case 2, 5: fabr = mat_pri * 0.3; break;
        case 3, 6: fabr = mat_pri * 0.35; break;
        case 1, 4: fabr = mat_pri * 0.28; break;
    }
    cost = mat_pri + man_obr + fabr;
    venta = cost + (cost * 0.45);
    System.out.println("El precio de venta es:"+ venta +"$");
}
}