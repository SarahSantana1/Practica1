import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String nombre;
        double horas;
        double pagoHoras;
        double salarioBruto, isr, salarioFinal;

        System.out.println("Ingresa el nombre del empleado: ");
        nombre = sc.nextLine();

        System.out.println("Ingresa las horas trabajadas: ");
        horas = sc.nextDouble();

        System.out.println("Ingrese el pago por hora: ");
        pagoHoras = sc.nextDouble();

        salarioBruto = horas * pagoHoras;
        isr = salarioBruto * 0.10;
        salarioFinal = salarioBruto - isr;


        if (salarioFinal > 12000){
            System.out.println("Empleado con ingresos altos");
        }
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario bruto: $" + salarioBruto);
        System.out.println("ISR(10%): $" + isr);
        System.out.println("Salario final: $" + salarioFinal);
    }
}