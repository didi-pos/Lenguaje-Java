import java.util.Scanner;
public class Parcial1_1{
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    int vehículo, minutos, oper = 0, i, dinero = 0, modulo, total = 0, recibo, oper_2;
    String placa = "";
    do{
    System.out.println("Ingrese (1) si su vehículo es automóvil, (2) si es motocicleta y (3) si es bicicleta: ");
    vehículo = scanner.nextInt();
    }while(vehículo < 1 || vehículo > 3);
    if (vehículo == 1 || vehículo == 2){
        System.out.println("Ingrese el número de placa con tres letras y tres números: ");
        placa = scanner.next();
    }
    System.out.println("Ingrese el número de minutos transcurrido de 1 - 180 minutos: ");
    do { 
        minutos = scanner.nextInt();
        if (minutos < 1 || minutos > 180){
            System.out.println("Ingrese un número correcto, porfavor: ");  
        }
    } while (minutos < 1 || minutos > 180);
    switch (vehículo){
        case 1: oper = 70 * minutos; break;
        case 2: oper = 50 * minutos; break;
        case 3: oper = 10 * minutos; break;
    }
    for(i = 0; i < oper; i += 50){
        
    }
    System.out.println("Debe pagar: "+ i +"$");
    System.out.println("Ingrese el dinero profavor: ");
    do {
        dinero = scanner.nextInt();
        modulo = dinero % 50;
        if (modulo == 0){
        total += dinero;
        }
        else{
            System.out.println("Ingrese un valor correcto, porfavor");
        }
    } while (total < i);
    System.out.println("Generando pago...");
    if (total == i){
        System.out.println("Transacción finalizada");
    }
    else{
        oper_2 = total - i;
        System.out.println("Valor devuelto: "+ oper_2 +" pesos m/c");
    }
    System.out.println("Desea, con (1) imprimir o con (2) no imprimier el recibo de pago");
        recibo = scanner.nextInt();
        if (recibo == 1){
            System.out.println("Parqueadero Plaza Central");
            System.out.println("El vehículo  de placas: "+ placa);
            System.out.println("Uso el parqueadero: "+ minutos +" minutos");
            System.out.println("Su pago es de "+ total +" pesos m/c");
        }
        else {
            System.out.println("Vuelva pronto, gracias");
        }
    System.out.println("Transacción finalizada");
}
}