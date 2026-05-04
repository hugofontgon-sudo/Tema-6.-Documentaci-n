package com.hugofont.tema4gradle;

/**
 * Representa la pelota del partido.
 */
public class Pelota {

    /** Equipo en posesión. */
    private Equipo equipo;

    /** Índice del jugador que posee la pelota. */
    private int indiceJugador;

    /**
     * Constructor de pelota.
     *
     * @param equipo Equipo con posesión.
     * @param indiceJugador Índice del jugador.
     */
    public Pelota(Equipo equipo, int indiceJugador) {
        this.equipo = equipo;
        this.indiceJugador = indiceJugador;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public int getIndiceJugador() {
        return indiceJugador;
    }

    public void setIndiceJugador(int indiceJugador) {
        this.indiceJugador = indiceJugador;
    }
}
