import java.util.Scanner;
public class Constructores_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        Carros minivan = new Carros(6, 50, 4);
        Carros deportivo = new Carros(2, 30, 10);
        System.out.println("La minivan puede recorrer: "+ minivan.Kilometros() +"km");
        System.out.println("El carro deprotivo puede recorrer: "+ deportivo.Kilometros() +"km");
        System.out.println("Ponga los kilometros para saber cuantos litros se necesitan en el tanque: ");
        int km = scanner.nextInt();
        System.out.println("La minivan necesita: "+ minivan.LitrosNecesarios(km) +"L en su tanque");
        System.out.println("El carro deportivo necesita: "+ deportivo.LitrosNecesarios(km) +"L en su tanque");
    }
}
class Carros {
    int pasajeros, tanque, kpl;
    public Carros(int p, int t, int k){
        pasajeros = p;
        tanque = t;
        kpl = k;
    }
    public int Kilometros(){
        return tanque * kpl;
    }
    public float LitrosNecesarios(int km){
        return km / kpl;
    }
}