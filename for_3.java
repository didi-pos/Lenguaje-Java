
import java.io.IOException;
public class for_3{
public static void main(String [] args) throws IOException{
    int i;
    System.out.println("Oprima la letra s para detener el programa");
    for (i = 0; (char)System.in.read() != 's'; i++){
        System.out.println("El numero es = "+ i);
    }
}
}