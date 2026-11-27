public class CreadorMago extends CreadorPersonaje {
    @Override
    public PersonajeRPG crearPersonaje(String nombre) {
        return new PersonajeRPG(nombre, "Mago", 85, 42, 10, "Bastón Arcano de Roble");
    }
}