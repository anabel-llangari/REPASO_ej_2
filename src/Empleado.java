public class Empleado {
    private String PrimerNombre;
    private String Apellido;
    private double salarioMensual;

    public Empleado(String PrimerNombre, String Apellido, double salarioMensual) {
        this.PrimerNombre = PrimerNombre;
        this.Apellido = Apellido;
        this.salarioMensual = salarioMensual;

    }

    public void setPrimerNombre(String primerNombre) {
        PrimerNombre = primerNombre;
    }

    public String getPrimerNombre() {
        return PrimerNombre;
    }

    public void setApellido(String apellido) {
        Apellido = apellido;
    }

    public String getApellido() {
        return Apellido;
    }

    public int setSalarioMensual(double salarioMensual) {
        if (salarioMensual > 0.0) {
            this.salarioMensual = salarioMensual;
            return 1;
        } else {
            System.out.println("No es válido el salario");
            return 0;
        }
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public double obtenerSalarioAnual(){
        return salarioMensual*12;
    }

}
