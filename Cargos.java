public final class Cargos {
    private Cargos() {}

    public static final String DIRECTOR = "Director";
    public static final String PROGRAMADOR = "Programador";
    public static final String SECRETARIO = "Secretario";

    /**
     * Devuelve los cargos válidos.
     * @return array con cargos
     */
    public static String[] todos() {
        return new String[] {DIRECTOR, PROGRAMADOR, SECRETARIO};
    }
}
