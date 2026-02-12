import java.util.Scanner;
import java.util.regex.Pattern;
public class ProyectoFinal {
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 String texto, textoCifrado = "", textoDescifrado = ""; int opcion, option, desplazamiento = 0;
 char[] alfabeto = "abcdefghijklmnñopqrstuvwxyz".toCharArray(), cifrado = new char[27];
 System.out.println("Anexe un texto, porfavor:");
 texto = scanner.nextLine();
 do {
    System.out.println("============================");
    System.out.println("====== MENÚ PRINCIPAL ======");
    System.out.println("============================");
    System.out.println("Seleccione una opción: ");
    System.out.println("1. Segmentar oraciones");
    System.out.println("2. Analizar sintácticamente");
    System.out.println("3. Cifrado (César)");
    System.out.println("4. Salir");
    System.out.println("============================");
    opcion = scanner.nextInt();
    switch (opcion) {
        case 1:
            System.out.println("Segmentando oraciones...");
            Segmentador.Texto(texto); break;
        case 2:
            System.out.println("Analizando sintácticamente...");
            Analizador.Sintactico(texto); break;
        case 3:
            do{
                System.out.println("Seleccione una opción: ");
                System.out.println("1. Alfabeto cifrado");
                System.out.println("2. Cifrado (César)");
                System.out.println("3. Descifrado (César)");
                System.out.println("4. Devolverse al menú");
                option = scanner.nextInt();
                switch(option) {
                    case 1:
                        System.out.println("Ingrese el desplazamiento:");
                        desplazamiento = scanner.nextInt();
                        System.out.println("Alfabeto de cifrado...");
                        cifrado = Cesar.crearAlfabetoCifrado(desplazamiento);
                        for(char a : alfabeto) {
                            System.out.print(a + ", ");
                        }
                        System.out.println();
                        for(char c : cifrado) {
                            System.out.print(c + ", ");
                        }
                        System.out.println(); desplazamiento = 0;
                        break;
                    case 2:
                        System.out.println("Ingrese el desplazamiento:");
                        desplazamiento = scanner.nextInt();
                        System.out.println("Cifrando...");
                        textoCifrado = Cesar.cifrarMensaje(texto, desplazamiento);
                        System.out.println(textoCifrado);
                        break;
                    case 3:
                        if(desplazamiento != 0) {
                            System.out.println("Descifrando...");
                            textoDescifrado = Cesar.descifrarMensaje(textoCifrado, desplazamiento);
                            System.out.println(textoDescifrado);
                        }
                        else {
                            System.out.println("No ah cifrado el mensaje");
                        }
                        break;
                    case 4:
                        System.out.println("Devolviendose al menú..."); break;
                    default:
                        System.out.println("Opción inválida, escoja una opción correcta:");
                }
            }while(option != 4); break;
        case 4:
            System.out.println("Saliendo..."); break;
        default:
            System.out.println("Opción inválida, escoja una opción correcta:");
    }
 } while (opcion != 4);
 }
}
class Segmentador {
 public static void Texto(String texto) {
 String seg[] = texto.split(" "), texto_seg = "<s>";
 for(int i = 0; i < seg.length; i++) {
    if(seg[i].endsWith(".") || seg[i].endsWith("?") || seg[i].endsWith("!") || seg[i].endsWith("\"") || seg[i].endsWith("'")) {
        if((i+1) < seg.length) {
            if(seg[i+1].startsWith("¿") || seg[i+1].startsWith("¡") || seg[i+1].startsWith("\"") || seg[i+1].startsWith("'"))
                texto_seg += seg[i] + "</s> ";
            else
                texto_seg += seg[i] + "</s> <s>";
        }
        else texto_seg += seg[i] + "</s> ";
    }
    else if(seg[i].startsWith("¿") || seg[i].startsWith("¡") || seg[i].startsWith("\"") || seg[i].startsWith("'")) {
        if((i-1) >= 0) {
            if(seg[i-1].endsWith(".") || seg[i-1].endsWith("?") || seg[i-1].endsWith("!") || seg[i-1].endsWith("\"") || seg[i-1].endsWith("'"))
                texto_seg += "<s>" + seg[i];
            else
                texto_seg += seg[i] + " ";
        }
    }
    else texto_seg += seg[i] + " ";
 }
 System.out.println("El texto segmentado es:\n" + texto_seg);
 }
}
class Analizador {
 String palabra; int cantidad, inicio, fin;
 public Analizador(String palabra, int cantidad, int inicio, int  fin) {
    this.palabra = palabra;
    this.cantidad = cantidad;
    this.inicio = inicio;
    this.fin = fin;
 }
 public static void Sintactico(String texto) {
 int cif[] = {0, 0, 0}, conta = 0, i, j;
 String seg[] = texto.split(" "), palabra = "";
 Analizador[] palabras = new Analizador[seg.length];
 for(i = 0; i < seg.length; i++) {
    seg[i] = seg[i].toLowerCase().replaceAll("[^a-záéíóúñ]+", "");
 }
 for(i = 0; i < seg.length; i++) {
    for(j = 0; j < seg.length; j++) {
        if(seg[i].equals(seg[j])) {
            palabra = seg[i];
            cif[0]++;
        }
    }
    for(j = 0; j < seg.length; j++) {
        if(seg[j].equals(palabra) && conta == 0) {
            cif[1] = j;
            conta++;
        }
    }
    conta = 0;
    for(j = palabras.length - 1; j >= 0; j--) {
        if(seg[j].equals(palabra) && conta == 0) {
            cif[2] = j;
            conta++;
        }
    }
        conta = 0;
    for(j = 0; j < palabras.length; j++) {
        if(palabras[j] != null) {
            if(palabras[j].palabra.equals(palabra)) {
                conta++;
            }
        }
    }
    if(conta == 0) {
        palabras[i] = new Analizador(palabra, cif[0], cif[1], cif[2]);
    }
    cif[0] = 0; cif[1] = 0; cif[2] = 0; conta = 0;
 }
 for (i = 0; i < palabras.length; i++) {
    if (palabras[i] != null) {
        System.out.println("Palabra: " + palabras[i].palabra + " - Veces: " + palabras[i].cantidad + " - Inicio: " + palabras[i].inicio + " - Fin: " + palabras[i].fin);
    }
 }
 }
}
class Cesar {
 public static char[] crearAlfabetoCifrado(int desplazamiento) {
    char[] alfabeto = "abcdefghijklmnñopqrstuvwxyz".toCharArray();
    char[] cifrado = new char[alfabeto.length];
    for (int i = 0; i < alfabeto.length; i++) {
        cifrado[i] = alfabeto[(i + desplazamiento) % alfabeto.length];
    }
    return cifrado;
 }
 public static String cifrarMensaje(String texto, int desplazamiento) {
    char[] alfabeto = "abcdefghijklmnñopqrstuvwxyz".toCharArray();
    char[] cifrado = crearAlfabetoCifrado(desplazamiento);
    char[] textoCifrado = texto.toLowerCase().toCharArray();
    for (int i = 0; i < textoCifrado.length; i++) {
        for (int j = 0; j < alfabeto.length; j++) {
            if (textoCifrado[i] == alfabeto[j]) {
                textoCifrado[i] = cifrado[j];
                break;
            }
        }
    }
    return new String(textoCifrado);
 }
 public static String descifrarMensaje(String textoCifrado, int desplazamiento) {
    char[] alfabeto = "abcdefghijklmnñopqrstuvwxyz".toCharArray();
    char[] cifrado = crearAlfabetoCifrado(desplazamiento);
    char[] textoDescifrado = textoCifrado.toLowerCase().toCharArray();
    for (int i = 0; i < textoDescifrado.length; i++) {
        for (int j = 0; j < cifrado.length; j++) {
            if (textoDescifrado[i] == cifrado[j]) {
                textoDescifrado[i] = alfabeto[j];
                break;
            }
        }
    }
    return new String(textoDescifrado);
 }
} //Grupo: Didier Posse y Juan Pablo Serrano