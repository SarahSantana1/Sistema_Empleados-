public class EmpleadoTiempoCompleto extends Empleado {

    protected double bono;

    @Override
    public void calcularSalario() {

        double salarioTotal = salario + bono;

        System.out.println("Nombre: " + nombre);
        System.out.println("Salario base: $" + salario);
        System.out.println("Bono: $" + bono);
        System.out.println("Salario total: $" + salarioTotal);
        System.out.println("----------------------");
    }
}