import java.util.Random;
public class Taller6{
    public static void main(String[] args) {
        int i, j = 0, Arreglo[][] = new int[10][10], Arreglo_2[][] = new int[10][10];
        String Arreglo_3[][] = new String[10][10], Arreglo_4[][] = new String[10][10];
        Random random = new Random();
        System.out.println("Esta es la matriz con las temperaturas:\n");
        for(i = 0; i < 10; i++){
            for(j = 0; j < 10; j++){
                Arreglo[i][j] = random.nextInt(100-30)+30;
                System.out.print(Arreglo[i][j]+ "\t");
            }
            System.out.println("\n");
        }
        Arreglo_2 = Errores.Encontrar(Arreglo);
        Arreglo_3 = Tonalidad.tonalidad(Arreglo);
        Arreglo_4 = Tonalidad.tonalidad(Arreglo_2);
        System.out.println("\n     -------------------------------o---------------------------------     ");
        System.out.println("\nEsta es la matriz con las temperaturas corregidas:\n");
        for(i = 0; i < 10; i++){
            for(j = 0; j < 10; j++){
                System.out.print(Arreglo_2[i][j]+ "\t");
            }
            System.out.println("\n");
        }
        System.out.println("\n     -------------------------------o---------------------------------     ");
        System.out.println("\nEsta es la matriz original con las tonalidades:\n");
        for(i = 0; i < 10; i++){
            for(j = 0; j < 10; j++){
                System.out.print(Arreglo_3[i][j]+ "\t");
            }
            System.out.println("\n");
        }
        System.out.println("\n     -------------------------------o---------------------------------     ");
        System.out.println("\nEsta es la matriz corregida con las tonalidades:\n");
        for(i = 0; i < 10; i++){
            for(j = 0; j < 10; j++){
              System.out.print(Arreglo_4[i][j]+ "\t");
            }
            System.out.println("\n");
        }
    }
}
class Errores{
    public static int[][] Encontrar(int[][] Arreglo){
        int i, j, k, l, a = 0, v = 0, e = 0, s = 0;
        float p;
        int ArregloC[][] = new int[10][10];
        int Arreglo_2[][] = new int[10][10];
        for (i = 0; i < 10; i++){
            for (j = 0; j < 10; j++){
                Arreglo_2[i][j] = Arreglo[i][j];
            }
        }
        for(i = 0; i < 10; i++){
            for(j = 0; j < 10; j++){
                for(k = i-1; k <= i+1; k++){
                    for(l = j-1; l <= j+1; l++){
                        if(k == i && l == j) continue;
                        else if(k >= 0 && k < 10 && l >= 0 && l < 10){
                            v++;
                            a = Arreglo_2[i][j]-Arreglo_2[k][l];
                            if(a <= -10 || a >= 10)
                                e++;
                        }
                        else continue;
                    }
                }
                if(v == e){
                    for(k = i-1; k <= i+1; k++){
                        for(l = j-1; l <= j+1; l++){
                            if(k == i && l == j) continue;
                            else if(k >= 0 && k < 10 && l >= 0 && l < 10){
                              s += Arreglo_2[k][l];
                            }
                            else continue;
                        }
                    }
                    p = (float) s / v;
                    s = s / v;
                    if(p - s > 0.5)
                        s++;
                    ArregloC[i][j] = s;
                }
                else{
                    ArregloC[i][j] = Arreglo_2[i][j];
                }
                a = 0; v = 0; e = 0; s = 0;
            }
        }
        return ArregloC;
    }
}
class Tonalidad{
    public static String[][] tonalidad(int[][] Arreglo){
        int i, j;
        int Arreglo_3[][] = new int[10][10];
        String ArregloT[][] = new String[10][10];
        for (i = 0; i < 10; i++)
            for (j = 0; j < 10; j++)
                Arreglo_3[i][j] = Arreglo[i][j];
        for(i = 0; i < 10; i++){
            for(j = 0; j < 10; j++){
                if(Arreglo_3[i][j] >= 30 && Arreglo_3[i][j] < 40)
                    ArregloT[i][j] = "!";
                else if(Arreglo_3[i][j] >= 40 && Arreglo_3[i][j] < 50)
                    ArregloT[i][j] = "#";
                else if(Arreglo_3[i][j] >= 50 && Arreglo_3[i][j] < 60)
                    ArregloT[i][j] = "$";
                else if(Arreglo_3[i][j] >= 60 && Arreglo_3[i][j] < 70)
                    ArregloT[i][j] = "%";
                else if(Arreglo_3[i][j] >= 70 && Arreglo_3[i][j] < 80)
                    ArregloT[i][j] = "~";
                else if(Arreglo_3[i][j] >= 80 && Arreglo_3[i][j] < 90)
                    ArregloT[i][j] = "^";
                else if(Arreglo_3[i][j] >= 90 && Arreglo_3[i][j] < 100)
                    ArregloT[i][j] = "*";
            }
        }
        return ArregloT;

    }
}
//Grupo: Didier Posse y Juan Pablo Serrano