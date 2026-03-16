import java.util.Arrays;

/**
 * Valida campos de Empleado según criterios de aceptación.
 */
public final class EmpleadoValidator {
    private EmpleadoValidator() {}

    public static boolean nombreValido(String nombre) {
        if (nombre == null) return false;
        String trimmed = nombre.trim();
        if (trimmed.isEmpty()) return false;
        String[] partes = trimmed.split("\\s+");
        return partes.length >= 2;
    }

    public static boolean cargoValido(String cargo) {
        if (cargo == null) return false;
        return Arrays.stream(Cargos.todos()).anyMatch(c -> c.equals(cargo));
    }

    public static boolean salarioValido(Double salario) {
        if (salario == null) return false;
        if (salario.isNaN()) return false;
        if (salario < 0) return false;
        return salario >= Constantes.SALARIO_MINIMO_CONVENIO;
    }

    public static void validar(Empleado e) {
        if (!nombreValido(e.getNombre()))
            throw new IllegalArgumentException("Nombre inválido");
        if (!cargoValido(e.getCargo()))
            throw new IllegalArgumentException("Cargo inválido");
        if (!salarioValido(e.getSalario()))
            throw new IllegalArgumentException("Salario inválido");
    }
}
