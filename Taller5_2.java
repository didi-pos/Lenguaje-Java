import java.util.Scanner;
public class Taller5_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int a, i, j;
        System.out.println("¿Cuantos datos quieres ingresar?: ");
        a = scanner.nextInt();
        String cristiano[] = new String[a], b;
        System.out.println("Ingrese los números:");
        for(i = 0; i < a; i++){
            cristiano[i] = scanner.next();
        }
        System.out.println("Así quedo lo lista:");
        for(i = 0; i < a; i++) {
            System.out.println("Elemento ["+ i +"]: "+cristiano[i]);
        }
        for(i = 0; i < a - 1; i++){
            for(j = 0; j < a - 1 - i; j++){
                if (cristiano[j].compareToIgnoreCase(cristiano[j + 1]) > 0) {
                    b = cristiano[j];
                    cristiano[j] = cristiano[j + 1];
                    cristiano[j + 1] = b;
                }
            }
        }

        System.out.println("Arreglo ordenado:");
        for(i = 0; i < a; i++) {
            System.out.println("Elemento ["+ i +"]: "+cristiano[i]);
        }
    }
}