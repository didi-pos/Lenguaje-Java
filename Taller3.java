import java.util.Locale;
import java.util.Scanner;
public class Taller3{
    public static double peso, altura, IMC, edad, porc_GC, valor_genero, TMB, TMB_activa;
    public static String genero = "M";
public static void main(String [] args){
    Scanner scanner = new Scanner (System.in);
    scanner.useLocale(Locale.US);
    String opcion = "si";
    do { 
        calcular_IMC();
        calcular_porcentaje_grasa();
        calcular_calorias_en_reposo();
        calcular_calorias_en_actividad();
        consumo_calorias_recomendado();
    do{
        if(!opcion.equals("si") || !opcion.equals("no")){
            System.out.println("Escriba una opción valida");
        }
        System.out.println("¿Desea volver a ejecutar el programa?: si o no");
        opcion = scanner.next();
        if(opcion.equals("si") || opcion.equals("no")){
            break;
        }
    }while (true);
    } while (opcion.equals("si"));
    scanner.close();
}
public static void calcular_IMC(){
    Scanner scanner = new Scanner (System.in);
    scanner.useLocale(Locale.US);
    do{
        if (peso < 0) {
            System.out.println("Escriba un número valido:");
        }
        System.out.println("Indique su peso en kg:");
        peso = scanner.nextDouble();
    }while(peso < 0);
    do{
        if (altura < 0) {
            System.out.println("Escriba un número valido:");
        }
        System.out.println("Indique su altura en metros:");
        altura = scanner.nextDouble();
    }while(altura < 0);
    IMC = peso / (altura * altura);
    System.out.println("Su indice de masa corporal es:" + IMC);
    if (IMC < 16){
        System.out.println("Presenta una delgadez severa");
    }else if (IMC >= 16 & IMC < 17){
        System.out.println("Presenta una delgadez moderada");
    }else if (IMC >= 17 & IMC < 18.5){
        System.out.println("Presenta una delgadez aceptable");
    }else if (IMC >= 18.5 & IMC < 25){
        System.out.println("Presenta un peso normal");
    }else if (IMC >= 25 & IMC < 30){
        System.out.println("Presenta un sobrepeso");
    }else if (IMC >= 30 & IMC < 35){
        System.out.println("Presenta una obesidad tipo I");
    }else if (IMC >= 35 & IMC < 40){
        System.out.println("Presenta una obesidad tipo II");
    }else if (IMC >= 40 & IMC < 50){
        System.out.println("Presenta una obesidad tipo III o mórbida");
    }else{
        System.out.println("Presenta una obesidad tipo IV o extrema");
    }
    }
public static void calcular_porcentaje_grasa(){
    Scanner scanner = new Scanner (System.in);
    scanner.useLocale(Locale.US);
    do{
        if (edad < 0) {
            System.out.println("Escriba un número valido:");
        }
        System.out.println("Indique su edad en años:");
        edad = scanner.nextInt();
    }while(edad < 0);
    do{
        if(!genero.equals("M") || !genero.equals("F")){
            System.out.println("Escriba una opción valida:");
        }
        System.out.println("Indique su género:(M)asculino o (F)emenino");
        genero = scanner.next();
        if(genero.equals("M") || genero.equals("F")){
            break;
        }
    }while(true);
    switch (genero) {
        case "M": valor_genero = 10.8; break;
        case "F": valor_genero = 0; break;
    }
    porc_GC = 1.2 * IMC + 0.23 * edad - 5.4 - valor_genero;
    System.out.println("Su porcentaje de grasa corporal es: " + porc_GC);
}
public static void calcular_calorias_en_reposo(){
    switch (genero) {
        case "M": valor_genero = 5; break;
        case "F": valor_genero = -161; break;
    }
    TMB = (10*peso) + (6.25*altura*100)-(5*edad) + valor_genero;
    System.out.println("Su tasa metabolica basal es: " + TMB);
}
public static void calcular_calorias_en_actividad(){
    Scanner scanner = new Scanner (System.in);
    scanner.useLocale(Locale.US);
    int actividad = 1; double valor_actividad = 0;
    do{
        if(actividad < 1 || actividad > 5){
            System.out.println("Escriba un número valido:");
        }
        System.out.println("Que tanta actividad fisica hace:");
        System.out.println("1. Poco o ningún ejercicio");
        System.out.println("2. Ejercicio ligero (1 a 3 días a la semana)");
        System.out.println("3. Ejercicio moderado (3 a 5 días a la semana)");
        System.out.println("4. Deportista (6 -7 días a la semana)");
        System.out.println("5. Atleta (entrenamientos mañana y tarde)");
        actividad = scanner.nextInt();
    }while(actividad < 1 || actividad > 5);
    switch(actividad){
        case 1: valor_actividad = 1.2; break;
        case 2: valor_actividad = 1.375; break;
        case 3: valor_actividad = 1.55; break;
        case 4: valor_actividad = 1.72; break;
        case 5: valor_actividad = 1.9; break;
    }
    TMB_activa = TMB * valor_actividad;
    System.out.println("Su tasa metabolica basal según actividad fisica es: " + TMB_activa);
}
public static void consumo_calorias_recomendado(){
    double recom_1, recom_2;
    if (edad >= 20 & edad < 30){
        if(genero.equals("M")){
            System.out.println("Su grasa corporal recomendado es: 11% - 20%");
        }if(genero.equals("F")){
            System.out.println("Su grasa corporal recomendado es: 16% - 28%");
        }
    }
    else if (edad >= 30 & edad < 40){
        if(genero.equals("M")){
            System.out.println("Su grasa corporal recomendado es: 12% - 21%");
        }if(genero.equals("F")){
            System.out.println("Su grasa corporal recomendado es: 17% - 29%");
        }
    }
    else if (edad >= 40 & edad < 50){
        if(genero.equals("M")){
            System.out.println("Su grasa corporal recomendado es: 14% - 23%");
        }if(genero.equals("F")){
            System.out.println("Su grasa corporal recomendado es: 18% - 30%");
        }
    }
    else if (edad >= 50 & edad < 60){
        if(genero.equals("M")){
            System.out.println("Su grasa corporal recomendado es: 15% - 24%");
        }if(genero.equals("F")){
            System.out.println("Su grasa corporal recomendado es: 19% - 31%");
        }
    }
    recom_1 = TMB * 0.8;
    recom_2 = TMB - 0.85;
    System.out.println("Se recomienda que su tasa metabólica basal sea de un: " + recom_1 + " a un " + recom_2);
}
}