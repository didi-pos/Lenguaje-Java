public class for_1{
public static void main(String [] args){
    double num, r_2, error;
    for (num = 1; num < 100; num ++){
        r_2 = Math.sqrt(num);
        System.out.println("La raíz cuadrada del numero = "+ r_2);
        error = num - (r_2*r_2);
        System.out.println("El error de el redondeo es = "+ error);
    }
}
}