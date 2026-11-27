public class Main {
    public static void main(String[] args) {
        CreadorPersonaje creadorGuerrero = new CreadorGuerrero();
        CreadorPersonaje creadorMago = new CreadorMago();
        CreadorPersonaje creadorArquero = new CreadorArquero();

        PersonajeRPG p1 = creadorGuerrero.crearPersonaje("Thorgar");
        PersonajeRPG p2 = creadorMago.crearPersonaje("Elyndra");
        PersonajeRPG p3 = creadorArquero.crearPersonaje("Kaelen");

        p1.mostrarFicha();
        p2.mostrarFicha();
        p3.mostrarFicha();
    }
}