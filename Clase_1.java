/*class _ifk{
public static void main(String[]args)
    {
    System.out.println("20/02/2025");
    int var_1 = 8, var_2 = 3, var_3 = var_1 + var_2;
    System.out.println("La variable 1 es:"+ var_1);
    System.out.println("Y la variable 2 es:"+ var_2);
    System.out.println("Y la variable 3 es:"+ var_3);

    }
}*/
import java.util.Scanner;
class Calculo_edad{
    public static void main(String[]args)
        {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Ingrese la fecha de hoy, porfavor:");
            System.out.println("Día:");
            int hoy_d = scanner.nextInt();
            System.out.println("Mes:");
            int hoy_m = scanner.nextInt();
            System.out.println("Año:");
            int hoy_a = scanner.nextInt();
            System.out.println("Ingrese la fecha de nacimiento, porfavor:");
            System.out.println("Día:");
            int dias = scanner.nextInt();
            System.out.println("Mes:");
            int meses = scanner.nextInt();
            System.out.println("Año:");
            int años = scanner.nextInt();
            if(dias < 0){
                dias = dias * -1;
            }
            else(meses < 0){
                meses = meses * -1; 
            }
            switch()
            int oper_d = hoy_d - dias, oper_a = hoy_a - años;
            int mes_d = oper_m * 30, año_d = oper_a * 365;
            int total = oper_d + mes_d + año_d;
            System.out.println("Usted tiene:"+total+"de días");
        }
}