import java.util.Scanner;
public class Ejercicio_1{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    int ch;
    char respuesta = 'k';
    do {
        System.out.println("Adivine una letra de A - Z");
        System.out.println("Puede iniciar  el ingreso de letras: ");
        do { 
            ch = scanner.nextShort();
        } while (ch == '\n' || ch == '\r');
        if(ch == respuesta) System.out.println("Ingrese el caracter correcto");
        else{
            System.out.println("Lo lamentamos siga intentando");
        }
        if(ch < respuesta) System.out.println("La letra esta demasiado abajo");
        else{
            System.out.println("Por arriba de lo que ingreso");
        }
    } while (ch != respuesta);
}
}