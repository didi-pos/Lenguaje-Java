import java.util.Scanner;
public class Taller5_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int a = 1, i, j, cont, repet = 0;
        System.out.println("¿Cuantos datos quieres ingresar?: ");
        do{
            if(a <= 0){
                System.out.println("Ponga una opción valida: ");
            }
            a = scanner.nextInt();
        }while(a <= 0);
        double cristiano[] = new double[a], b, c, d = 0;
        System.out.println("Ingrese los números:");
        for(i = 0; i < a; i++){
            cristiano[i] = scanner.nextDouble();
        }
        System.out.println("Así quedo lo lista:");
        for (i = 0; i < a; i++) {
            System.out.println("Elemento ["+ i +"]: "+ cristiano[i]);
        }
        for(i = 0; i < a-1; i++){
            for(j = 0; j < a-1-i; j++){
                if(cristiano[j] > cristiano[j+1]){
                    b = cristiano[j];
                    cristiano[j] = cristiano[j+1];
                    cristiano[j+1] = b;
                }
            }
        }
        System.out.println("Así quedo la lista organizada:");
        for(i = 0; i < a; i++){
            System.out.println("Elemento["+ i +"] = "+ cristiano[i]);
        }
        System.out.println("Valor mínimo: "+ cristiano[0]);
        System.out.println("Valor máximo: "+ cristiano[a-1]);
        System.out.println("Rango: "+ (cristiano[a-1]-cristiano[0]));
        if(a % 2 == 0) {
            c = (cristiano[a/2]+cristiano[(a/2)-1])/2;
            System.out.println("La mediana está en el Elemento["+ ((a/2)-1) + "] y el Elemento ["+ (a/2) +"]");
            System.out.println("La mediana es: "+ c);
        }
        else{
            System.out.println("La mediana está en el Elemento["+ (((a+1)/2)-1) + "]");
            System.out.println("La mediana es: "+ cristiano[((a+1)/2)-1]);
        }
        for(i = 0; i < a; i++){
            cont = 0;
            for(j = 0; j < a; j++){
                if(cristiano[i] == cristiano[j]){
                    cont++;
                }
            }
            if(cont > repet){
                repet = cont;
            }
        }
        System.out.print("La(s) Moda(s): ");
        for(i = 0; i < a; i++){
            cont = 0;
            boolean yaContado = false;
            for(j = 0; j < i; j++){
                if (cristiano[i] == cristiano[j]) {
                    yaContado = true;
                    break;
                }
            }
            if (yaContado) continue;
            for(j = 0; j < a; j++){
                if (cristiano[i] == cristiano[j]) {
                    cont++;
                }
            }
            if(cont == repet){
                System.out.print(cristiano[i] + " ");
            }
        }
        System.out.println("\nSe repite(n): " + repet);
    }    
}
//Grupo: Didier Posse y Juan Pablo Serrano