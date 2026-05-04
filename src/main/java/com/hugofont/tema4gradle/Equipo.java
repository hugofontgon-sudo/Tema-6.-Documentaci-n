package com.hugofont.tema4gradle;

/**
 * Representa un equipo de fútbol.
 */
public class Equipo {

    /** Nombre del equipo. */
    private String nombre;

    /** Jugadores del equipo. */
    private Jugador[] jugadores;

    /** Goles marcados durante el partido. */
    private int goles;

    /**
     * Constructor del equipo.
     *
     * @param nombre Nombre del equipo.
     * @param jugadores Array de jugadores.
     */
    public Equipo(String nombre, Jugador[] jugadores) {
        this.nombre = nombre;
        this.jugadores = jugadores;
        this.goles = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public Jugador[] getJugadores() {
        return jugadores;
    }

    public int getGoles() {
        return goles;
    }

    /**
     * Incrementa el marcador del equipo.
     */
    public void marcarGol() {
        goles++;
    }
}
