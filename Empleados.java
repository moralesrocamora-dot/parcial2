import java.util.Arrays;

/**
 * Gestión de la lista de empleados.
 */
public class Empleados {
    /**
     * Array que contiene los empleados.
     */
    private Empleado[] lista;

    /**
     * Número actual de empleados en la lista.
     */
    private int count = 0;

    /**
     * Crea el contenedor de empleados con capacidad inicial.
     * @param capacidad capacidad máxima
     */
    public Empleados(int capacidad) {
        this.lista = new Empleado[Math.max(1, capacidad)];
    }

    /**
     * Añade un empleado a la lista.
     * @param e empleado a añadir
     * @throws IllegalStateException si la lista está llena
     */
    public void darAltaEmpleado(Empleado e) {
        if (count >= lista.length) {
            // redimensionar
            lista = Arrays.copyOf(lista, lista.length * 2);
        }
        lista[count++] = e;
        System.out.println(Constantes.MENSAJE_ALTA + ": " + e.getNombre());
    }

    /**
     * Muestra por pantalla el listado de empleados.
     */
    public void mostrarListado() {
        System.out.println(Constantes.TITULO_LISTADO);
        for (int i = 0; i < count; i++) {
            System.out.println((i+1) + ". " + lista[i]);
        }
    }

    /**
     * Aumenta el salario de un empleado identificado por nombre en porcentaje.
     * Si hay varios con el mismo nombre, aumenta el primero encontrado.
     * @param nombre nombre del empleado
     * @param porcentaje porcentaje a aplicar (p.ej. 10 significa +10%)
     * @return true si se aplicó, false si no se encontró
     */
    public boolean aumentarSalario(String nombre, double porcentaje) {
        for (int i = 0; i < count; i++) {
            if (lista[i].getNombre().equalsIgnoreCase(nombre)) {
                double nuevo = lista[i].getSalario() * (1 + porcentaje / 100.0);
                lista[i].setSalario(nuevo);
                System.out.println(Constantes.MENSAJE_AUMENTO + " " + nombre + ": " + porcentaje + "%");
                return true;
            }
        }
        return false;
    }

    /**
     * Devuelve los empleados actuales (copia del array hasta count).
     * @return array de empleados
     */
    public Empleado[] obtenerLista() {
        return Arrays.copyOf(lista, count);
    }
}