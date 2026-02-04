
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner  sc = new Scanner(System.in);
        int opcion;

        do{
            System.out.println("\n Menu principal");
            System.out.println("1. Cuenta Bancaria");
            System.out.println("2. Polimorfismo con empleados");
            System.out.println("3. Ocultamiento de atributos");
            System.out.println("4. Arrays y referencias");
            System.out.println("0. Salir");
            System.out.println("Seleccione una opcion");
            opcion =  sc.nextInt();

             switch (opcion) {
                case 1:
                    ejercicioCuentaBancaria();
                    break;
                case 2:
                    ejercicioPolimorfismo();
                    break;
                case 3:
                    ejercicioOcultamiento();
                    break;
                case 4:
                    ejercicioArrays();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 0);

        sc.close();
    }

    
    static void ejercicioCuentaBancaria() {
        CuentaBancaria cuenta = new CuentaBancaria("001-ABC", 1000);
        cuenta.depositar(500);
        cuenta.retirar(200);
        System.out.println("Saldo final: " + cuenta.getSaldo());
    }

    static void ejercicioPolimorfismo() {
        Empleado emp1 = new EmpleadoFijo(15000);
        Empleado emp2 = new EmpleadoPorHora(120, 80);

        System.out.println("Salario empleado fijo: " + emp1.calcularSalario());
        System.out.println("Salario empleado por hora: " + emp2.calcularSalario());
    }

    
    static void ejercicioOcultamiento() {
        A obj = new B();
        System.out.println("Valor de x: " + obj.x);
    }

   
    static void ejercicioArrays() {
        int[] array1 = {1, 2, 3};
        int[] array2 = array1;

        array2[0] = 99;

        System.out.println("Contenido de array1:");
        for (int n : array1) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
        


    

    
}




           