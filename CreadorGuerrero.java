public class CreadorGuerrero extends CreadorPersonaje {
    @Override
    public PersonajeRPG crearPersonaje(String nombre) {
        return new PersonajeRPG(nombre, "Guerrero", 150, 28, 22, "Espada Bastarda de Acero");
    }
}