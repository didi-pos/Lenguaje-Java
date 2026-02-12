public class Constructores_2 {
    public static void main(String[] args) {
        Empleados empleado1 = new Empleados("Pepito Perez", 01, 3200000);
        Empleados empleado2 = new Empleados("David Muñoz", 02, 2400000);
        Empleados empleado3 = new Empleados("Leonel Messi", 03, 4000000);
        Empleados empleado4 = new Empleados("Cristiano Ronaldo", 04, 4500000);
        Empleados[] empleadosRH = {empleado1, empleado2};
        Empleados[] empleadosTIC = {empleado3, empleado4};
        Departamentos departamentoRH = new Departamentos("Recursos Humanos", empleadosRH);
        Departamentos departamentoTIC = new Departamentos("Tecnologías de la Información", empleadosTIC);
        departamentoRH.MostrarDepart();
        departamentoTIC.MostrarDepart();
    }
}
class Empleados {
    private String nombre; int id; double salario;
    public Empleados(String nombre, int id, double salario){
        this.nombre = nombre;
        this.id = id;
        this.salario = salario;
    }
    public void MostrarEmple(){
        System.out.println("Nombre: "+ nombre +" | Identificación: "+ id +" | Salario: "+ salario);
    }
}
class Departamentos {
    private String nombre;
    public Empleados[] empleados;
    public Departamentos(String nombre, Empleados[] empleados){
        this.nombre = nombre;
        this.empleados = empleados;
    }
    public void MostrarDepart(){
        System.out.println("********** Departamento: "+ nombre +" **********");
        for(Empleados i: empleados){
            i.MostrarEmple();
        }
        System.out.println();
    }
}