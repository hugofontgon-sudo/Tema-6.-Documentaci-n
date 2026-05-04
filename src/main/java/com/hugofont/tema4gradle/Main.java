package com.hugofont.tema4gradle;

import net.datafaker.Faker;

import java.util.Random;

/**
 * Clase principal que ejecuta el simulador de fútbol.
 */
public class Main {

    /** Generador aleatorio. */
    private static final Random random = new Random();

    /** Narrador del partido. */
    private static final Narrador narrador = new Narrador();

    /**
     * Método principal.
     *
     * @param args Argumentos de ejecución.
     * @throws InterruptedException Si ocurre un error durante la pausa.
     */
    public static void main(String[] args) throws InterruptedException {

        Equipo equipo1 = crearEquipo("Valencia FC");
        Equipo equipo2 = crearEquipo("Real Madrid");

        narrador.narrar("Comienza el partido entre " + equipo1.getNombre() + " y " + equipo2.getNombre());

        Equipo equipoInicial = random.nextBoolean() ? equipo1 : equipo2;

        Pelota pelota = new Pelota(equipoInicial, 5);

        narrador.narrar("Saca de centro " + equipoInicial.getNombre());

        long inicio = System.currentTimeMillis();
        long duracion = 3 * 60 * 1000;

        while (System.currentTimeMillis() - inicio < duracion) {

            Equipo atacante = pelota.getEquipo();
            Equipo defensor = atacante == equipo1 ? equipo2 : equipo1;

            int indice = pelota.getIndiceJugador();

            Jugador jugadorAtacante = atacante.getJugadores()[indice];
            Jugador jugadorDefensor;

            if (indice >= 7) {
                jugadorDefensor = defensor.getJugadores()[0];
            } else {
                jugadorDefensor = defensor.getJugadores()[10 - indice];
            }

            String accion;

            if (indice == 10) {
                accion = "tiro";
            } else if (indice >= 7) {
                int opcion = random.nextInt(3);

                if (opcion == 0) {
                    accion = "pase";
                } else if (opcion == 1) {
                    accion = "regate";
                } else {
                    accion = "tiro";
                }
            } else {
                accion = random.nextBoolean() ? "pase" : "regate";
            }

            switch (accion) {
                case "pase":
                    realizarPase(pelota, atacante, defensor, jugadorAtacante, jugadorDefensor);
                    break;

                case "regate":
                    realizarRegate(pelota, atacante, defensor, jugadorAtacante, jugadorDefensor);
                    break;

                case "tiro":
                    realizarTiro(pelota, atacante, defensor, jugadorAtacante, jugadorDefensor);
                    break;
            }

            Thread.sleep(2000);
        }

        narrador.narrar("Final del partido");
        narrador.narrar(equipo1.getNombre() + " " + equipo1.getGoles() + " - "
                + equipo2.getGoles() + " " + equipo2.getNombre());
    }

    /**
     * Crea un equipo completo con jugadores aleatorios.
     *
     * @param nombre Nombre del equipo.
     * @return Equipo generado.
     */
    private static Equipo crearEquipo(String nombre) {

        Faker faker = new Faker();

        Jugador[] jugadores = new Jugador[11];

        for (int i = 0; i < jugadores.length; i++) {

            String nombreJugador = faker.name().fullName();

            jugadores[i] = new Jugador(
                    i + 1,
                    nombreJugador,
                    random.nextInt(101),
                    random.nextInt(101),
                    random.nextInt(101),
                    random.nextInt(101),
                    random.nextInt(101)
            );
        }

        return new Equipo(nombre, jugadores);
    }

    /**
     * Ejecuta una acción de pase.
     *
     * @param pelota            Pelota del partido.
     * @param atacante          Equipo atacante.
     * @param defensor          Equipo defensor.
     * @param jugadorAtacante   Jugador que realiza el pase.
     * @param jugadorDefensor   Rival defensor.
     */
    private static void realizarPase(Pelota pelota,
                                     Equipo atacante,
                                     Equipo defensor,
                                     Jugador jugadorAtacante,
                                     Jugador jugadorDefensor) {

        int valorPase = aplicarVariacion(jugadorAtacante.getPase());
        int valorDefensa = aplicarVariacion(jugadorDefensor.getDefensa());

        if (valorPase > valorDefensa) {

            int nuevoIndice = pelota.getIndiceJugador() + 1;

            Jugador receptor = atacante.getJugadores()[nuevoIndice];

            narrador.narrar(jugadorAtacante.getNombre()
                    + " combina con "
                    + receptor.getNombre());

            pelota.setIndiceJugador(nuevoIndice);

        } else {

            narrador.narrar(jugadorAtacante.getNombre()
                    + " intenta el pase pero "
                    + jugadorDefensor.getNombre()
                    + " recupera la pelota");

            cambiarPosesion(pelota, defensor);
        }
    }

    /**
     * Ejecuta una acción de regate.
     *
     * @param pelota            Pelota del partido.
     * @param atacante          Equipo atacante.
     * @param defensor          Equipo defensor.
     * @param jugadorAtacante   Jugador que realiza el regate.
     * @param jugadorDefensor   Rival defensor.
     */
    private static void realizarRegate(Pelota pelota,
                                       Equipo atacante,
                                       Equipo defensor,
                                       Jugador jugadorAtacante,
                                       Jugador jugadorDefensor) {

        int valorRegate = aplicarVariacion(jugadorAtacante.getRegate());
        int valorDefensa = aplicarVariacion(jugadorDefensor.getDefensa());

        if (valorRegate > valorDefensa) {

            int indiceActual = pelota.getIndiceJugador();

            Jugador[] jugadores = atacante.getJugadores();

            Jugador aux = jugadores[indiceActual + 1];
            jugadores[indiceActual + 1] = jugadores[indiceActual];
            jugadores[indiceActual] = aux;

            pelota.setIndiceJugador(indiceActual + 1);

            narrador.narrar(jugadorAtacante.getNombre()
                    + " supera en el regate a "
                    + jugadorDefensor.getNombre());

        } else {

            narrador.narrar(jugadorAtacante.getNombre()
                    + " intenta regatear pero "
                    + jugadorDefensor.getNombre()
                    + " le roba la pelota");

            cambiarPosesion(pelota, defensor);
        }
    }

    /**
     * Ejecuta una acción de tiro.
     *
     * @param pelota            Pelota del partido.
     * @param atacante          Equipo atacante.
     * @param defensor          Equipo defensor.
     * @param jugadorAtacante   Jugador que dispara.
     * @param portero           Portero rival.
     */
    private static void realizarTiro(Pelota pelota,
                                     Equipo atacante,
                                     Equipo defensor,
                                     Jugador jugadorAtacante,
                                     Jugador portero) {

        int indice = pelota.getIndiceJugador();

        double tiroBase = jugadorAtacante.getTiro();

        double tiroCalculado = tiroBase * (1 - (10 - indice) * 0.10);

        tiroCalculado = aplicarVariacion((int) tiroCalculado);

        int valorPortero = aplicarVariacion(portero.getPortero());

        narrador.narrar(jugadorAtacante.getNombre() + " dispara a portería");

        if (tiroCalculado > valorPortero) {

            atacante.marcarGol();

            narrador.narrar("GOOOOOOL de " + jugadorAtacante.getNombre());

            narrador.narrar(atacante.getNombre() + " " + atacante.getGoles()
                    + " - " + defensor.getGoles() + " " + defensor.getNombre());

            cambiarPosesion(pelota, defensor);

        } else {

            narrador.narrar(portero.getNombre()
                    + " realiza una gran parada");

            cambiarPosesion(pelota, defensor);
        }
    }

    /**
     * Cambia la posesión de la pelota.
     *
     * @param pelota Pelota del partido.
     * @param equipo Nuevo equipo con posesión.
     */
    private static void cambiarPosesion(Pelota pelota, Equipo equipo) {

        pelota.setEquipo(equipo);
        pelota.setIndiceJugador(0);
    }

    /**
     * Aplica una variación aleatoria entre -10% y +10%.
     *
     * @param valor Valor original.
     * @return Valor modificado.
     */
    private static int aplicarVariacion(int valor) {

        double variacion = 0.9 + (random.nextDouble() * 0.2);

        return (int) (valor * variacion);
    }
}