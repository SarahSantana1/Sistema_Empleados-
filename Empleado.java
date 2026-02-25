public class Empleado {
    
    protected String nombre;
    protected double salario;

    public void calcularSalario(){
        System.out.println("Salario base: $" +salario);
    }
}