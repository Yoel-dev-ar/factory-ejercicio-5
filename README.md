Ejercicio 5: Generador de Personajes para Videojuego de Rol (Patrón Factory Method)
Temática
Videojuegos RPG — Creación de personajes con estadísticas iniciales y arma predeterminada según su clase.

Consigna
Contexto del problema: Un videojuego de rol permite a los jugadores seleccionar diferentes clases de personajes (como Guerreros, Magos y Arqueros), cada uno con estadísticas iniciales, atributos de combate y equipamiento predeterminado característico.

Objetivo de aprendizaje: Controlar la creación de jerarquías de objetos complejos con configuraciones iniciales diferenciadas mediante factorías especializadas.

Requisitos funcionales:

Instanciar personajes con atributos de vida, ataque y defensa específicos según la clase seleccionada.

Proveer un método de fábrica que construya el personaje y le asigne automáticamente su arma inicial correspondiente.

Restricciones técnicas:

La lógica de asignación de atributos iniciales debe residir dentro de las subclases creadoras o de los productos concretos, evitando bloques condicionales gigantescos en el cliente.

El código cliente debe solicitar la creación del personaje únicamente indicando el tipo deseado a la estructura creadora.

Explicación lógica
Producto complejo: PersonajeRPG concentra nombre, clase, estadísticas de combate (vida, ataque, defensa) y armaInicial en un objeto configurado.

Factorías por clase: CreadorPersonaje define crearPersonaje(String nombre), mientras CreadorGuerrero, CreadorMago y CreadorArquero encapsulan los valores iniciales y el arma de cada clase.

Cliente sin condicionales: Main solicita cada personaje a la fábrica correspondiente pasando solo el nombre, evitando grandes cadenas if/else o switch de construcción en el cliente.

Estructura del ejercicio
PersonajeRPG.java: Modelo del personaje con atributos y equipamiento inicial.

CreadorPersonaje.java: Clase creadora abstracta con el Factory Method crearPersonaje(String nombre).

CreadorGuerrero.java, CreadorMago.java y CreadorArquero.java: Factorías concretas por clase de personaje.

Main.java: Crea personajes de cada clase y muestra sus fichas.