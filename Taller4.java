import java.util.Scanner;
public class Taller4 {
    static Productos[] productos = new Productos[30];
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int seleccion = 1;
        do{
            if(seleccion < 1 || seleccion > 3){
                System.out.println("\nEscoja una opción correcta:");
            }
            System.out.println("========================================");
            System.out.println("=======Base de datos Homecenter=========");
            System.out.println("========================================");
            System.out.println("Escoja la opción para ejecutar:");
            System.out.println("1. Ingresar la pieza en el inventario");
            System.out.println("2. Revisar el inventario");
            System.out.println("3. Salir del programa");
            System.out.println("========================================");
            seleccion = scanner.nextInt();
            switch(seleccion){
                case 1: IngresarPieza(); break;
                case 2: RevisarInventario(); break;
                case 3: return;
            }
        } while(true);
    }
    public static void IngresarPieza(){
        Scanner scanner = new Scanner (System.in);
        String contraseña; int seleccion = 1;
        System.out.println("\nIngrese porfavor la contraseña:");
        contraseña = scanner.next();
        if(contraseña.equals("POO2025")){
            System.out.println();
            do{
                if(seleccion < 0 || seleccion > 3){
                    System.out.println("\nEscoja una opción correcta:");
                }
                System.out.println("Ingresar pieza:");
                System.out.println("1. Ingresar pieza nueva");
                System.out.println("2. Modificar pieza");
                System.out.println("3. Eliminar pieza");
                System.out.println("0. Volver al menu principal");
                seleccion = scanner.nextInt();
                switch(seleccion){
                case 1: AddInventario(); break;
                case 2: ModInventario(); break;
                case 3: QuitInventario(); break;
                case 0: return;
                }
            }while(true);
        }
        else{
            System.out.println("Contraseña incorrecta\n");
            return;
        }    
    }
    public static void AddInventario(){
        Scanner scanner = new Scanner (System.in);
        String nombre; int id = 1, cantidad = 0, precio = 0;
        System.out.println("\nIngresé el nombre del producto:");
        nombre = scanner.next();
        do{
            if(id < 1 || id > 30){
                System.out.println("\nEscoja una opción correcta:");
            }
            System.out.println("Ingresé el ID del producto, de 1 a 30:");
            id = scanner.nextInt();
        }while(id < 1 || id > 30);
        do{
            if(cantidad < 0){
                System.out.println("\nEscoja una opción correcta:");
            }
            System.out.println("Ingresé la cantidad del producto:");
            cantidad = scanner.nextInt();
        }while(cantidad < 0);
        do{
            if(precio < 0){
                System.out.println("\nEscoja una opción correcta:");
            }
            System.out.println("Ingresé el precio del producto:");
            precio = scanner.nextInt();
        }while(precio < 0);
        productos[id - 1] = new Productos(nombre, id, cantidad, precio);
        System.out.println("Producto agregado correctamente\n");
        }
    public static void ModInventario(){
        Scanner scanner = new Scanner (System.in);
        String nombre; int id = 1, cantidad = 0, precio = 0;
        System.out.println();
        do{
            if(id < 1 || id > 30){
                System.out.println("\nEscoja una opción correcta:");
            }
            System.out.println("Ingresé el ID del producto que desea modificar, de 1 a 30:");
            id = scanner.nextInt();
        }while(id < 1 || id > 30);
        if(productos[id - 1] != null){
            System.out.println("Ingresé el nombre del producto que desea modificar:");
            nombre = scanner.next();
            do{
                if(cantidad < 0){
                    System.out.println("\nEscoja una opción correcta:");
                }
                System.out.println("Ingresé la cantidad que desea modificar del producto:");
                cantidad = scanner.nextInt();
            }while(cantidad < 0);
            do{
                if(precio < 0){
                    System.out.println("\nEscoja una opción correcta:");
                }
                System.out.println("Ingresé el precio que desea modificar del producto:");
                precio = scanner.nextInt();
            }while(precio < 0);
            productos[id - 1].setNombre(nombre);
            productos[id - 1].setCantidad(cantidad);
            productos[id - 1].setPrecio(precio);
            System.out.println("Producto modificado correctamente\n");
        }
        else{
            System.out.println("El producto no se encuentra registrado\n");
        }
    }
    public static void QuitInventario(){
        Scanner scanner = new Scanner (System.in);
        int id = 1;
        do{
            if(id < 1 || id > 30){
                System.out.println("\nEscoja una opción correcta:");
            }
            System.out.println("Ingresé el ID del producto que desea eliminar, de 1 a 30:");
            id = scanner.nextInt();
        }while(id < 1 || id > 30);
        if(productos[id - 1] != null){
            productos[id - 1] = null;
            System.out.println("Producto eliminado correctamente\n");
        }
        else{
            System.out.println("El producto no se encuentra registrado\n");
        }
    }
    public static void RevisarInventario(){
        for(Productos p: productos){
            if(p != null){
                p.Inventario();
            }
        }
    }
}
class Productos {
    String nombre; int id; int cantidad; int precio;
    public Productos(String nombre, int id, int cantidad, int precio){
        this.nombre = nombre;
        this.id = id;
        this.cantidad = cantidad;
        this.precio = precio;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }
    public void setPrecio(int precio){
        this.precio = precio;
    }
    public void Inventario(){
        System.out.println("ID "+ id +": "+ nombre +" Cantidad "+ cantidad +" Precio($)"+ precio);
    }
}
// Grupo: Didier Posse y Juan Pablo Serrano