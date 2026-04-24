import java.util.Scanner;

public class PruebaEmpleado{
    public static void main(String[] args){
        Empleado empleado1 = new Empleado("Juan", "Perez", 200.50);
        Empleado empleado2 = new Empleado("Gabriel", "H", 300.00);

        System.out.printf("Salario Anual 1 $%.2f%n",empleado1.obtenerSalarioAnual());
        System.out.printf("%nSalario Anual 2 $%.2f%n",empleado2.obtenerSalarioAnual());

        System.out.printf("%nSe realizó un aumento del 10%% a cada empleado");

        System.out.printf("%nSalario Anual 1 ACTUALIZADO $%.2f%n",empleado1.obtenerSalarioAnual()*1.1);
        System.out.printf("%nSalario Anual 2 ACTUALIZADO $%.2f%n",empleado2.obtenerSalarioAnual()*1.1);
    }
}
