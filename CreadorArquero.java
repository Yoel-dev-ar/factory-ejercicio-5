public class CreadorArquero extends CreadorPersonaje {
    @Override
    public PersonajeRPG crearPersonaje(String nombre) {
        return new PersonajeRPG(nombre, "Arquero", 110, 34, 15, "Arco Compuesto de Fresno");
    }
}