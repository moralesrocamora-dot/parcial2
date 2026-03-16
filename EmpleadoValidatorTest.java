import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class EmpleadoValidatorTest {

    @Test
    void nombreValido_casoValido() {
        assertTrue(EmpleadoValidator.nombreValido("Ana Pérez"));
    }

    @Test
    void nombreValido_casoInvalido_vacio() {
        assertFalse(EmpleadoValidator.nombreValido(""));
    }

    @Test
    void nombreValido_casoInvalido_unaPalabra() {
        assertFalse(EmpleadoValidator.nombreValido("Ana"));
    }

    @Test
    void cargoValido_casosValidos() {
        assertTrue(EmpleadoValidator.cargoValido(Cargos.DIRECTOR));
        assertTrue(EmpleadoValidator.cargoValido(Cargos.PROGRAMADOR));
        assertTrue(EmpleadoValidator.cargoValido(Cargos.SECRETARIO));
    }

    @Test
    void cargoValido_casoInvalido() {
        assertFalse(EmpleadoValidator.cargoValido("Chef"));
    }

    @Test
    void salarioValido_casoValido() {
        assertTrue(EmpleadoValidator.salarioValido(2000.0));
    }

    @Test
    void salarioValido_casoInvalido_negativo() {
        assertFalse(EmpleadoValidator.salarioValido(-1.0));
    }

    @Test
    void salarioValido_casoInvalido_porDebajoConvenio() {
        assertFalse(EmpleadoValidator.salarioValido(900.0));
    }

    @Test
    void validarEmpleado_valido_noLanza() {
        Empleado e = new Empleado("Ana Pérez", Cargos.DIRECTOR, 2000.0);
        assertDoesNotThrow(() -> EmpleadoValidator.validar(e));
    }

    @Test
    void validarEmpleado_invalido_lanza() {
        Empleado e = new Empleado("Ana", "Chef", 900.0);
        assertThrows(IllegalArgumentException.class, () -> EmpleadoValidator.validar(e));
    }
}