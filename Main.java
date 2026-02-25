public class Main {
    public static void main(String[] args) {

        EmpleadoTiempoCompleto empleado = new EmpleadoTiempoCompleto();

        empleado.nombre = "Sarah";
        empleado.salario = 10000;
        empleado.bono = 2500;

        empleado.calcularSalario();
    }
}