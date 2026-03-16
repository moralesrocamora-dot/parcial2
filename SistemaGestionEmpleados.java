public class SistemaGestionEmpleados {
    public static void main(String[] args) {
        Empleados empleados = new Empleados(5);

        // Dar de alta los 3 empleados del ejemplo usando Cargos
        empleados.darAltaEmpleado(new Empleado("Ana Pérez", Cargos.DIRECTOR, 3000));
        empleados.darAltaEmpleado(new Empleado("Luis Gómez", Cargos.PROGRAMADOR, 2000));
        empleados.darAltaEmpleado(new Empleado("María Ruiz", Cargos.SECRETARIO, 1500));

        // Mostrar listado
        empleados.mostrarListado();

        // Aumentar salario de "Luis Gómez" en 10%
        empleados.aumentarSalario("Luis Gómez", 10);

        // Mostrar listado actualizado
        empleados.mostrarListado();
    }
}