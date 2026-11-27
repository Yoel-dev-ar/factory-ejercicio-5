public class PersonajeRPG {
    private final String nombre;
    private final String clase;
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final String armaInicial;

    public PersonajeRPG(String nombre, String clase, int vida, int ataque, int defensa, String armaInicial) {
        this.nombre = nombre;
        this.clase = clase;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.armaInicial = armaInicial;
    }

    public void mostrarFicha() {
        System.out.println("=== [" + clase + "] " + nombre + " ===");
        System.out.println("  Vida: " + vida + " | Ataque: " + ataque + " | Defensa: " + defensa);
        System.out.println("  Arma inicial: " + armaInicial);
    }
}